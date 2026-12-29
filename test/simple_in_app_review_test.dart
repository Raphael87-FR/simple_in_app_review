import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:simple_in_app_review/simple_in_app_review.dart';

void main() {
  final binding = TestWidgetsFlutterBinding.ensureInitialized();
  const channel = MethodChannel('simple_in_app_review');

  test(
    'sends exactly one Review Request, without arguments, and completes',
    () async {
      final calls = <MethodCall>[];
      binding.defaultBinaryMessenger.setMockMethodCallHandler(channel, (
        call,
      ) async {
        calls.add(call);
        return null;
      });
      addTearDown(
        () => binding.defaultBinaryMessenger.setMockMethodCallHandler(
          channel,
          null,
        ),
      );

      await expectLater(requestReview(), completes);

      expect(calls, [isMethodCall('requestReview', arguments: null)]);
    },
  );
}
