# Changelog

## 3.0.5
### Changed
- Performance: explosion ray casts run on all CPU cores (ArchaicLib 1.46.0 `ParallelRays`); rays reaching unloaded chunks are replayed on the server thread, so craters are identical. Requires ArchaicLib 1.46.0+.

## 3.0.4
### Changed
- Performance (profiled on TNTx500): the explosion ray cast collected blocks in a `HashSet<BlockPos>`, whose 1.12 hash collides massively in big volumes - most of the server freeze. Now a long-keyed set (ArchaicLib `BlockPosSet`), same blocks, same shape.
- The explosion packet no longer carries every destroyed block (100k+ for big TNT; the client broke each one with particles and froze at ~1 fps). It carries an even sample for debris particles; the chunks themselves are resent. Requires ArchaicLib 1.45.0+.

## 3.0.3
### Fixed
- Thrown dynamites really no longer explode in the thrower: the client copy (which does not know its thrower) decided the impact on its own and blew up at the player; impact is now server-only and the client plays the effects on a status packet.
### Changed
- Performance: ray count of every explosion is capped to what its radius needs (high "smoothness" configs cast up to 190k rays per blast); TNT chains resend changed chunks once per tick instead of once per blast. Requires ArchaicLib 1.44.1+.

## 3.0.2
### Fixed
- Thrown dynamites (Nuclear etc.) no longer hit and detonate on the player who threw them.
### Changed
- Performance: all TNT/dynamite explosions write their blocks through ArchaicLib 1.44.0 `BlastBatch` (no per-block lighting, neighbour cascades or block packets; one chunk resend at the end) - removes the big freezes. Block/damage calculation runs on the server only instead of being duplicated on the client. Requires ArchaicLib 1.44.0+.

## 3.0.1
### Changed
- Performance: uses ArchaicLib 1.40.0 FastRandom instead of java.util.Random, plus the 1.40.0 cached block-state / allocation-free legacy world calls. Requires ArchaicLib 1.40.0+.

