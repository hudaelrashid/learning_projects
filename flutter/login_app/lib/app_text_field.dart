import 'package:flutter/material.dart';

class AppTextField extends StatelessWidget {
  final String title;
  final String hint;
  final TextInputType type;
  final bool isPassword;

  const AppTextField({
    super.key,
    required this.title,
    required this.hint,
    this.type = TextInputType.text,
    this.isPassword = false,
  });

  @override
  Widget build(BuildContext context) {
    return Material(
      color: Colors.white,
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Text(
            title,
            style: TextStyle(fontWeight: FontWeight.w500, fontSize: 14),
          ),
          TextFormField(
            obscureText: isPassword,
            keyboardType: type,
            decoration: InputDecoration(
              hintText: hint,
              hintStyle: TextStyle(
                color: Color.fromRGBO(179, 179, 179, 1),
                fontSize: 14,
              ),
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
                borderSide: const BorderSide(
                  color: Color(0xFF6B8BDE),
                  width: 1.5,
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }
}
