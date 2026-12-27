import 'package:flutter/material.dart';

class ResetPasswordScreen extends StatefulWidget {
  const ResetPasswordScreen({super.key});

  @override
  State<ResetPasswordScreen> createState() => _ResetPasswordScreenState();
}

class _ResetPasswordScreenState extends State<ResetPasswordScreen> {
  TextEditingController forgetPassController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    late bool isActive = forgetPassController.text.isNotEmpty;
    return Scaffold(
      body: Padding(
        padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 32),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Container(
              width: 42,
              height: 42,
              decoration: BoxDecoration(
                shape: BoxShape.circle,
                color: Color.fromRGBO(236, 236, 236, 1),
              ),
              child: Padding(
                padding: EdgeInsets.symmetric(horizontal: 4.0),
                child: IconButton(
                  onPressed: () {
                    Navigator.pop(context);
                  },
                  icon: Icon(Icons.arrow_back_ios),
                ),
              ),
            ),
            SizedBox(height: 32),
            Text(
              "Forgot password",
              style: TextStyle(fontSize: 20, fontWeight: FontWeight.w600),
            ),
            SizedBox(height: 2),
            Text(
              "Please enter your email to reset the password",
              style: TextStyle(
                fontSize: 14,
                fontWeight: FontWeight.w600,
                color: Color.fromRGBO(152, 152, 152, 1),
              ),
            ),
            SizedBox(height: 32),
            Text(
              "Enter Email",
              style: TextStyle(fontSize: 14, fontWeight: FontWeight.w600),
            ),
            TextFormField(
              controller: forgetPassController,
              onChanged: (value) {
                setState(() {});
              },
              decoration: InputDecoration(
                hintText: "Enter your email",
                hintStyle: TextStyle(
                  color: Color.fromRGBO(179, 179, 179, 1),
                  fontSize: 14,
                ),
                contentPadding: const EdgeInsets.all(16),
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
            SizedBox(height: 64),
            Center(
              child: InkWell(
                onTap: isActive == true
                    ? () {
                        print("Password Rested");
                      }
                    : null,

                child: Container(
                  width: double.infinity,
                  height: 56,
                  decoration: BoxDecoration(
                    color: isActive == true
                        ? Color.fromRGBO(100, 141, 219, 1)
                        : Color.fromRGBO(100, 141, 219, 0.4),
                    borderRadius: BorderRadius.circular(12),
                  ),
                  child: Center(
                    child: Text(
                      "Reset Password",
                      style: TextStyle(
                        fontSize: 16,
                        fontWeight: FontWeight.w500,
                        color: Colors.white,
                      ),
                    ),
                  ),
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
