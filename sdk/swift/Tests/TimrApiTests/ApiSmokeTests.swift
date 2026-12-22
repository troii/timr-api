import Foundation
import XCTest
import TimrApi

final class ApiSmokeTests: XCTestCase {
    func testCredentialsStayScopedToTheRequestConfiguration() {
        let credential = URLCredential(user: "user", password: "example", persistence: .none)
        let configuration = TimrAPIConfiguration(credential: credential)
        let request = UserAPI.getUserWithRequestBuilder(id: "user123", apiConfiguration: configuration)

        let otherRequest = UserAPI.getUserWithRequestBuilder(id: "user123", apiConfiguration: TimrAPIConfiguration())

        XCTAssertEqual(request.credential, credential)
        XCTAssertNil(otherRequest.credential)
    }

    func testAuthenticatedRequestTargetsEndpointAndFixtureDecodes() throws {
        let configuration = TimrAPIConfiguration(basePath: "https://example.test/v1", customHeaders: ["Authorization": "Bearer token-abc"])
        let request = UserAPI.getUserWithRequestBuilder(id: "user123", apiConfiguration: configuration)
        let fixture = fixtureURL("user.json")
        let user = try configuration.codableHelper.jsonDecoder.decode(User.self, from: Data(contentsOf: fixture))

        XCTAssertEqual(request.method, "GET")
        XCTAssertEqual(request.URLString, "https://example.test/v1/users/user123")
        XCTAssertEqual(request.headers["Authorization"], "Bearer token-abc")
        XCTAssertEqual(user.id, "user123")
        XCTAssertEqual(user.fullname, "John Doe")
    }

    func testAccountBookingsPageDecodesBalanceAndInitializationAliases() throws {
        let fixture = try Data(contentsOf: fixtureURL("account-bookings.json"))
        let page = try TimrAPIConfiguration.shared.codableHelper.jsonDecoder.decode(AccountBookingsPage.self, from: fixture)

        XCTAssertEqual(page.data.count, 4)
        guard case let .typeAccountsBalance(balance)? = page.data.first else {
            return XCTFail("Expected a balance booking first")
        }
        XCTAssertEqual(balance.id, "b1")
        XCTAssertEqual(balance.workFromHomeDaysFull, 3)

        let initializationTypes = page.data.dropFirst().compactMap { booking -> AccountBookingType? in
            guard case let .typeAccountsInitialization(initialization) = booking else { return nil }
            return initialization.bookingType
        }
        XCTAssertEqual(initializationTypes.map(\.rawValue), ["initialization", "re_entry", "user_entry"])
    }

    private func fixtureURL(_ name: String) -> URL {
        URL(fileURLWithPath: #filePath)
            .deletingLastPathComponent()
            .deletingLastPathComponent()
            .deletingLastPathComponent()
            .deletingLastPathComponent()
            .appendingPathComponent("test-fixtures")
            .appendingPathComponent(name)
    }
}
