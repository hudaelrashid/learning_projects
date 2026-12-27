import 'package:dio/dio.dart';
import 'package:flutter/material.dart';
import 'package:users_app/user_details_screen.dart';

class UsersScreen extends StatefulWidget {
  const UsersScreen({super.key});

  @override
  State<UsersScreen> createState() => _UsersScreenState();
}

class _UsersScreenState extends State<UsersScreen> {
  Dio dio = Dio();
  List users = [];
  String? errorMessage;
  String urlPath = "https://dummyjson.com/users";

  void getUsersData() async {
    try {
      final response = await dio.get(urlPath);
      if (!mounted) return; // screen closed? stop here
      setState(() {
        users = response.data["users"];
      });
    } catch (e) {
      debugPrint("Error: $e");
      if (!mounted) return; // same check here
      setState(() {
        errorMessage = e.toString();
      });
    }
  }

  @override
  void initState() {
    // TODO: implement initState
    super.initState();
    getUsersData();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text(
          "Users List",
          style: TextStyle(
            fontSize: 24,
            fontWeight: FontWeight.bold,
            color: Colors.black,
          ),
        ),
        centerTitle: true,
      ),
      body: (errorMessage != null)
          ? Center(child: Text(errorMessage!))
          : (users.isEmpty)
          ? Center(child: CircularProgressIndicator())
          : Padding(
              padding: const EdgeInsets.symmetric(
                vertical: 32.0,
                horizontal: 16,
              ),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.center,
                spacing: 32,
                children: [
                  Expanded(
                    child: ListView.separated(
                      itemBuilder: (context, index) {
                        return InkWell(
                          onTap: () {
                            Navigator.push(
                              context,
                              MaterialPageRoute(
                                builder: (context) =>
                                    UserDetailsScreen(user: users[index]),
                              ),
                            );
                          },
                          child: Row(
                            mainAxisAlignment: MainAxisAlignment.start,
                            spacing: 8,
                            children: [
                              CircleAvatar(
                                maxRadius: 40,
                                backgroundImage: NetworkImage(
                                  users[index]["image"],
                                ),
                              ),
                              Expanded(
                                child: Column(
                                  crossAxisAlignment: CrossAxisAlignment.start,
                                  children: [
                                    Text(users[index]["username"]),
                                    Text(users[index]["email"]),
                                  ],
                                ),
                              ),
                            ],
                          ),
                        );
                      },
                      separatorBuilder: (context, index) {
                        return Divider();
                      },
                      itemCount: users.length,
                    ),
                  ),
                ],
              ),
            ),
    );
  }
}
