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

The generated client is `TimrAPI`. Requests are `async`/`await` and run through Alamofire.

```swift
import TimrApi

TimrAPI.customHeaders = ["Authorization": "Bearer \(accessToken)"]

let cars = try await CarAPI.fetchCars()
for car in cars.data {
    print("\(car.name) (\(car.plate))")
}
```

`TimrAPI.basePath` defaults to `https://api.timr.com/v1`; set it to point at another
environment.

## Migrating from the Swift 5 generator

Static configuration still applies to requests by default. To keep credentials and headers
separate across concurrent clients, pass a dedicated `TimrAPIConfiguration` to each call.
For example, use `try await CarAPI.fetchCars(apiConfiguration: configuration)`.
Request builders still require an explicit `addCredential()` for URL credentials.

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

Authorization endpoint: `https://system.timr.com/id/oauth2/authorize`

## Support

[info@timr.com](mailto:info@timr.com)

## License

Apache License 2.0
