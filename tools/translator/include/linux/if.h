#pragma once
#define IFNAMSIZ 16
struct ifreq { char ifr_name[IFNAMSIZ]; union { short ifru_flags; int ifru_ivalue; char pad[16]; } ifr_ifru; };
#define ifr_flags ifr_ifru.ifru_flags
