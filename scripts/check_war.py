#!/usr/bin/env python3
"""Check a completed Estudio Álvarez WAR without extracting or deploying it."""
import argparse
import hashlib
import re
import sys
import zipfile


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("war", help="Path to the completed WAR")
    parser.add_argument("--sha256", help="Expected SHA-256 from the source artifact")
    args = parser.parse_args()
    if args.sha256 and not re.fullmatch(r"[0-9a-fA-F]{64}", args.sha256):
        parser.error("--sha256 debe tener 64 dígitos hexadecimales")

    try:
        with open(args.war, "rb") as stream:
            with zipfile.ZipFile(stream) as archive:
                descriptor = archive.getinfo("WEB-INF/web.xml")
                if descriptor.is_dir() or not descriptor.file_size:
                    raise ValueError("WEB-INF/web.xml está vacío")
                bad_entry = archive.testzip()
                if bad_entry is not None:
                    raise ValueError("Falló la comprobación CRC en " + repr(bad_entry))
            stream.seek(0)
            digest = hashlib.sha256()
            for block in iter(lambda: stream.read(1024 * 1024), b""):
                digest.update(block)
        checksum = digest.hexdigest()
        if args.sha256 and args.sha256.lower() != checksum:
            raise ValueError("El SHA-256 no coincide con el original")
    except (OSError, KeyError, ValueError, RuntimeError, zipfile.BadZipFile) as error:
        print("WAR rechazado: " + str(error), file=sys.stderr)
        return 1

    print(checksum)
    return 0


if __name__ == "__main__":
    sys.exit(main())
