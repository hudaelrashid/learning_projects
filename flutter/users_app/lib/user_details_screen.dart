import 'package:flutter/material.dart';

class UserDetailsScreen extends StatelessWidget {
  final Map user;
  const UserDetailsScreen({super.key, required this.user});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(
          "User Details",
          style: TextStyle(
            fontSize: 24,
            fontWeight: FontWeight.bold,
            color: Colors.black,
          ),
        ),
        centerTitle: true,
        shape: Border(bottom: BorderSide(color: Colors.grey.shade300)),
      ),
      body: Column(
        crossAxisAlignment: CrossAxisAlignment.center,
        children: [
          SizedBox(height: 48),
          Center(
            child: CircleAvatar(
              maxRadius: 48,
              backgroundImage: NetworkImage(user["image"]),
            ),
          ),
          SizedBox(height: 16),
          Text(
            "${user['firstName']} ${user['lastName']}",
            textAlign: TextAlign.center,
            style: TextStyle(fontSize: 22, fontWeight: FontWeight.bold),
          ),
          SizedBox(height: 32),
          ListTile(
            leading: Icon(Icons.person_2_rounded),
            title: Text(
              "UserName",
              style: TextStyle(fontWeight: FontWeight.bold),
            ),
            subtitle: Text(user["username"]),
          ),
          ListTile(
            leading: Icon(Icons.email_rounded),
            title: Text("Email", style: TextStyle(fontWeight: FontWeight.bold)),
            subtitle: Text(user["email"]),
          ),
          ListTile(
            leading: Icon(Icons.phone_enabled_rounded),
            title: Text("Phone", style: TextStyle(fontWeight: FontWeight.bold)),
            subtitle: Text(user["phone"]),
          ),
          ListTile(
            leading: Icon(Icons.cake_rounded),
            title: Text("Age", style: TextStyle(fontWeight: FontWeight.bold)),
            subtitle: Text("${user["age"]}"),
          ),
        ],
      ),
    );
  }
}
