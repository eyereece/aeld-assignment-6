SUMMARY = "AESD multithreaded socket server"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/eyereece/aeld-assignment-3-and-later.git;protocol=ssh;branch=main"
SRCREV = "e6e36a69283d42053ec33e0bf3792543d94bf318"

PV = "1.0+git"

inherit update-rc.d

INITSCRIPT_NAME = "aesdsocket-start-stop"
INITSCRIPT_PARAMS = "defaults 99 01"

do_configure() {
    :
}

do_compile() {
    oe_runmake -C "${S}/server" \
        CC="${CC}" \
        CFLAGS="${CFLAGS} -Wall -Wextra -Werror -pthread ${LDFLAGS}"
}

do_install() {
    install -d "${D}${bindir}"
    install -d "${D}${sysconfdir}/init.d"

    install -m 0755 "${S}/server/aesdsocket" \
        "${D}${bindir}/aesdsocket"

    install -m 0755 "${S}/server/aesdsocket-start-stop" \
        "${D}${sysconfdir}/init.d/aesdsocket-start-stop"
}

FILES:${PN} += "${bindir}/aesdsocket"
FILES:${PN} += "${sysconfdir}/init.d/aesdsocket-start-stop"
