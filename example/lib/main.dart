import 'package:material_ui/material_ui.dart';
import 'package:simple_in_app_review/simple_in_app_review.dart';

void main() => runApp(const ExampleApp());

class ExampleApp extends StatelessWidget {
  const ExampleApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      home: Scaffold(
        body: Center(
          // Do not do this in a real app: the review prompt may not appear, so
          // the user could tap the button and see nothing happen. Call
          // requestReview() after a moment the user enjoyed instead.
          child: FilledButton(
            onPressed: requestReview,
            child: Text('Request a review'),
          ),
        ),
      ),
    );
  }
}
