// swift-tools-version: 5.9

import PackageDescription

let package = Package(
    name: "ProjectMobile",
    platforms: [
        .iOS(.v17)
    ],
    products: [
        .library(
            name: "ProjectMobile",
            targets: ["ProjectMobile"]
        ),
    ],
    dependencies: [
    ],
    targets: [
        .target(
            name: "ProjectMobile",
            dependencies: [],
            path: "ProjectMobile",
            exclude: [
                "Assets.xcassets",
                "Preview Content",
            ]
        ),
        .testTarget(
            name: "ProjectMobileTests",
            dependencies: ["ProjectMobile"],
            path: "ProjectMobileTests"
        ),
    ]
)
