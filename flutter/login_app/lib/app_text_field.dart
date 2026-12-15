import 'package:flutter/widgets.dart';
import 'package:material_ui/material_ui.dart';

class TextField extends StatelessWidget {
  final String hint;
  final TextInputType type;
  final bool isPassword;

  const TextField({
    super.key,
    required this.hint,
    this.type = TextInputType.text,
    this.isPassword = false,
  });

  @override
  Widget build(BuildContext context) {
    return TextFormField(
      obscureText: isPassword,
      keyboardType: type,
      decoration: InputDecoration(
        hintText: hint,
        contentPadding: const EdgeInsets.all(16),
        suffixIcon: isPassword
            ? Icon(Icons.visibility_off_outlined, color: Colors.grey)
            : null,
        enabledBorder: OutlineInputBorder(
          borderRadius: BorderRadius.circular(8),
          borderSide: const BorderSide(color: Color(0xFFDADADA)),
        ),
        focusedBorder: OutlineInputBorder(
          borderRadius: BorderRadius.circular(8),
          borderSide: const BorderSide(color: Color(0xFF6B8BDE), width: 1.5),
        ),
      ),
    );
  }
}
