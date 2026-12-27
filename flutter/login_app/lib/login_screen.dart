import 'package:flutter/material.dart';
import 'package:login_app/primary_button.dart';
import 'package:login_app/reset_password_screen.dart';
import 'package:login_app/social_button.dart';
import 'package:login_app/app_text_field.dart';

class LoginScreen extends StatelessWidget {
  const LoginScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Color.fromRGBO(255, 255, 255, 1),
      body: SafeArea(
        child: SingleChildScrollView(
          child: Padding(
            padding: const EdgeInsets.symmetric(
              vertical: 32.0,
              horizontal: 16.0,
            ),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                buildTitle(),
                const SizedBox(height: 32),
                AppTextField(
                  title: "Your Email",
                  hint: "Enter Your Email",
                  isPassword: false,
                  type: TextInputType.emailAddress,
                ),
                const SizedBox(height: 16),
                AppTextField(
                  title: "Password",
                  type: TextInputType.visiblePassword,
                  isPassword: true,
                  hint: "Enter Your Password",
                ),
                buildForgotPasswordRow(context),
                const SizedBox(height: 32),
                PrimaryButton(
                  text: "Continue",
                  onTap: () {
                    print("Login is Successful");
                  },
                ),
                const SizedBox(height: 32),
                buildOrDivider(),
                const SizedBox(height: 32),
                SocialButton(
                  text: "Login with Apple",
                  iconPath: 'assets/images/apple.png',
                  onTap: () {
                    print("Login successfully with apple");
                  },
                ),
                const SizedBox(height: 16),
                SocialButton(
                  text: "Login with Google",
                  iconPath: 'assets/images/google.png',
                  onTap: () {
                    print("Login successfully with google");
                  },
                ),
                const SizedBox(height: 32),
                buildSignUpRow(),
              ],
            ),
          ),
        ),
      ),
    );
  }

  Widget buildForgotPasswordRow(BuildContext context) {
    return Row(
      children: [
        Text(
          "Wrong Password",
          style: TextStyle(
            color: Color.fromRGBO(217, 217, 217, 1),
            fontSize: 16,
          ),
        ),
        Spacer(),
        TextButton(
          onPressed: () {
            Navigator.push(
              context,
              MaterialPageRoute(builder: (_) => ResetPasswordScreen()),
            );
          },
          child: Text(
            'Forgot password?',
            style: TextStyle(
              fontSize: 16,
              fontWeight: FontWeight.w600,
              color: Color.fromRGBO(100, 141, 219, 1),
            ),
          ),
        ),
      ],
    );
  }

  Widget buildTitle() {
    return const Text(
      "Login",
      style: TextStyle(
        fontWeight: FontWeight.w600,
        fontSize: 36,
        color: Colors.black,
      ),
    );
  }

  Widget buildOrDivider() {
    return Row(
      children: [
        Expanded(
          child: Divider(
            color: Colors.grey.shade300,
            thickness: 1,
            indent: 100,
          ),
        ),
        Padding(
          padding: EdgeInsets.symmetric(horizontal: 12),
          child: Text(
            'Or',
            style: TextStyle(
              color: Colors.grey.shade400,
              fontSize: 14,
              fontWeight: FontWeight.bold,
            ),
          ),
        ),
        Expanded(
          child: Divider(
            color: Colors.grey.shade300,
            thickness: 1,
            endIndent: 100,
          ),
        ),
      ],
    );
  }

  Widget buildSignUpRow() {
    return Row(
      mainAxisAlignment: MainAxisAlignment.center,
      children: [
        const Text(
          "Don't have an account? ",
          style: TextStyle(color: Colors.grey, fontSize: 14),
        ),
        GestureDetector(
          onTap: () {
            print("Go to Sign up page");
          },
          child: Text(
            "Sign up",
            style: TextStyle(
              color: Color.fromRGBO(100, 141, 219, 1),
              fontSize: 14,
              fontWeight: FontWeight.w600,
            ),
          ),
        ),
      ],
    );
  }
}
