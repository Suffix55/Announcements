cd "C:\Users\saefg\IdeaProjects\ChristmasAnnouncements"

@"
# Announcements

A lightweight server announcement plugin for Paper and Bukkit-compatible Minecraft servers.

## Commands

- ``/announce <message>`` (alias: ``/annc``) — Broadcasts a centered announcement title banner (``ANNOUNCEMENT``) with your message as the subtitle and confirms with ``announcement sent!`` in chat.

## Version Compatibility

Pick the release that matches your server version and Java runtime:

| Plugin Version | Minecraft Versions | ``api-version`` | Java Required |
| --- | --- | --- | --- |
| **1.1.0** | 26.3 | ``'26.3'`` | Java 25 |
| **1.0.1** | 26.1 – 26.2 | ``'26.1'`` | Java 25 |
| **1.0.0** | 1.21 – 1.21.11 | ``'1.21'`` | Java 21 |
| **1.0.2** | 1.20 – 1.20.6 | ``'1.20'`` | Java 17+ |

## Building

Requires Maven and the JDK matching your target version:

``````bash
mvn clean package
