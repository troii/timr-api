import Foundation
import XCTest
@testable import TimrApi

final class ApiSmokeTests: XCTestCase {
    func testCredentialsAreOptInAndUseTheRequestConfiguration() {
        let credential = URLCredential(user: "user", password: "example", persistence: .none)
        let configuration = TimrAPIConfiguration(credential: credential)
        let request = UserAPI.getUserWithRequestBuilder(id: "user123", apiConfiguration: configuration)

        XCTAssertNil(request.credential)
        XCTAssertEqual(request.addCredential().credential, credential)
    }

    func testAuthenticatedRequestTargetsEndpointAndFixtureDecodes() throws {
        TimrAPI.basePath = "https://example.test/v1"
        TimrAPI.customHeaders = ["Authorization": "Bearer token-abc"]
        defer {
            TimrAPI.basePath = "https://api.timr.com/v1"
            TimrAPI.customHeaders = [:]
        }

        let request = UserAPI.getUserWithRequestBuilder(id: "user123")
        let fixture = fixtureURL("user.json")
        let user = try CodableHelper.jsonDecoder.decode(User.self, from: Data(contentsOf: fixture))

        XCTAssertEqual(request.method, "GET")
        XCTAssertEqual(request.URLString, "https://example.test/v1/users/user123")
        XCTAssertEqual(request.headers["Authorization"], "Bearer token-abc")
        XCTAssertEqual(user.id, "user123")
        XCTAssertEqual(user.fullname, "John Doe")
    }

    func testAccountBookingsPageDecodesBalanceAndInitializationAliases() throws {
        let fixture = try Data(contentsOf: fixtureURL("account-bookings.json"))
        let page = try CodableHelper.jsonDecoder.decode(AccountBookingsPage.self, from: fixture)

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
