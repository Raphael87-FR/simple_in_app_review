import Flutter
import StoreKit
import UIKit
import os

public class SimpleInAppReviewPlugin: NSObject, FlutterPlugin {
  private static let logger = Logger(subsystem: "simple_in_app_review", category: "requestReview")

  public static func register(with registrar: FlutterPluginRegistrar) {
    let channel = FlutterMethodChannel(
      name: "simple_in_app_review", binaryMessenger: registrar.messenger())
    registrar.addMethodCallDelegate(SimpleInAppReviewPlugin(), channel: channel)
  }

  public func handle(_ call: FlutterMethodCall, result: @escaping FlutterResult) {
    guard call.method == "requestReview" else {
      result(FlutterMethodNotImplemented)
      return
    }
    // Flutter delivers method calls on the main thread.
    MainActor.assumeIsolated { Self.requestReview() }
    result(nil)
  }

  @MainActor private static func requestReview() {
    let windowScenes = UIApplication.shared.connectedScenes.compactMap { $0 as? UIWindowScene }
    guard let scene = windowScenes.first(where: { $0.activationState == .foregroundActive }) else {
      logger.error("Review request not made: the app has no active window scene.")
      return
    }
    if #available(iOS 16.0, *) {
      AppStore.requestReview(in: scene)
    } else {
      SKStoreReviewController.requestReview(in: scene)
    }
  }
}
