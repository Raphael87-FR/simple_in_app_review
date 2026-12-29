// swift-tools-version: 5.9

import PackageDescription

let package = Package(
    name: "simple_in_app_review",
    platforms: [
        .iOS("15.0")
    ],
    products: [
        .library(name: "simple-in-app-review", targets: ["simple_in_app_review"])
    ],
    dependencies: [
        .package(name: "FlutterFramework", path: "../FlutterFramework")
    ],
    targets: [
        .target(
            name: "simple_in_app_review",
            dependencies: [
                .product(name: "FlutterFramework", package: "FlutterFramework")
            ]
        )
    ]
)
