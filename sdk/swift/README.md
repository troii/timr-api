# TimrApi

Official Swift client for the [timr](https://www.timr.com) API.

The timr API exposes the recordings a user makes — working times, project times and drive
logs — together with the master data they refer to: users, teams, tasks, cars, working time
types, work schedule models and holiday calendars.

**Full API reference: [developer.timr.com](https://developer.timr.com)**

## Installation

The package requires Swift 6 and Alamofire 5.10.2 or later in the 5.x series.
Minimum deployment targets are iOS 13, macOS 10.15, tvOS 13 and watchOS 6.

### Swift Package Manager

```swift
.package(url: "https://github.com/troii/timr-api-swift", from: "1.0.0")
```

### CocoaPods

```ruby
pod 'TimrApi'
```

## Usage

Create one configuration per signed-in account and reuse it across API calls. Alamofire's
`AuthenticationInterceptor` applies the bearer token and coordinates refreshes across concurrent
requests. Add Alamofire to the app target's dependencies to use the example below.

```swift
import Alamofire
import Foundation
import TimrApi

func makeConfiguration(credential: OAuthCredential, renew: @escaping @Sendable () async throws -> OAuthCredential) -> TimrAPIConfiguration {
    let authenticator = OAuthAuthenticator(renew: renew)
    let interceptor = AuthenticationInterceptor(authenticator: authenticator, credential: credential)
    return TimrAPIConfiguration(interceptor: interceptor)
}

func printCars(configuration: TimrAPIConfiguration) async throws {
    let cars = try await CarAPI.fetchCars(apiConfiguration: configuration)
    for car in cars.data {
        print("\(car.name) (\(car.plate))")
    }
}
```

Calls that omit `apiConfiguration` use `TimrAPIConfiguration.shared`. The default `basePath`
is `https://api.timr.com/v1`.

## Migrating from the Swift 5 generator

- Move static `TimrAPI` and `Configuration` settings to a `TimrAPIConfiguration` instance.
  Access its encoder and decoder through `configuration.codableHelper`.
- Each request builder automatically copies the configuration's optional `URLCredential`
  for authentication challenges. Remove chained `addCredential()` calls. For OAuth, leave
  `credential` unset on the configuration and pass the OAuth credential to the interceptor.
- Models use `JSONValue` for free-form JSON such as metadata. Replace `AnyCodable` values
  with the corresponding enum cases. Use `Encodable` in place of `JSONEncodable`.
- Async methods declare `throws(ErrorResponse)`. Method references and overrides must
  account for the added configuration parameter.
- Request builders require Sendable response types and `@Sendable` completion handlers.
  Set `apiResponseQueue` on the configuration before calling `execute(completion:)`.

## Authentication

The API uses OAuth 2.0. Two flows are supported:

| Flow | Use for | Scopes |
| --- | --- | --- |
| `client_credentials` | server-to-server integrations acting as the client | `openid`, `timrclient` |
| `authorization_code` (with PKCE) | acting on behalf of a timr user | `openid`, `offline_access` |

### Implementing OAuthAuthenticator

Pass the initial access token and its expiry to `makeConfiguration` as an `OAuthCredential`.
The `renew` closure calls your app's OAuth client and returns a fresh credential. Use a separate
session for the token endpoint so the refresh request never waits on its own interceptor.

```swift
struct OAuthCredential: AuthenticationCredential, Sendable {
    let accessToken: String
    let expiresAt: Date

    var requiresRefresh: Bool { expiresAt.timeIntervalSinceNow <= 60 }
}

final class OAuthAuthenticator: Authenticator {
    private let renew: @Sendable () async throws -> OAuthCredential

    init(renew: @escaping @Sendable () async throws -> OAuthCredential) {
        self.renew = renew
    }

    func apply(_ credential: OAuthCredential, to urlRequest: inout URLRequest) {
        urlRequest.headers.update(.authorization(bearerToken: credential.accessToken))
    }

    func refresh(
        _ credential: OAuthCredential,
        for session: Session,
        completion: @escaping @Sendable (Result<OAuthCredential, any Error>) -> Void
    ) {
        _Concurrency.Task {
            do {
                let updated = try await renew()
                completion(.success(updated))
            } catch {
                completion(.failure(error))
            }
        }
    }

    func didRequest(_ urlRequest: URLRequest, with response: HTTPURLResponse, failDueToAuthenticationError error: any Error) -> Bool {
        response.statusCode == 401
    }

    func isRequest(_ urlRequest: URLRequest, authenticatedWith credential: OAuthCredential) -> Bool {
        urlRequest.value(forHTTPHeaderField: "Authorization") == "Bearer \(credential.accessToken)"
    }
}
```

The interceptor refreshes within 60 seconds of expiry or after a `401 Unauthorized`.
If another request already refreshed the token, `isRequest` lets Alamofire retry with the
new token without refreshing again. A `403 Forbidden` does not trigger a refresh.

For authorization code with PKCE, request `offline_access` and have `renew` exchange the
stored refresh token. Save any replacement refresh token before returning. For client
credentials, request a new access token on the server. See the [authentication guide](../../site/guides/01-authentication.md)
for the authorization and token endpoints and example requests.

## Support

[info@timr.com](mailto:info@timr.com)

## License

Apache License 2.0
