# Source Generated with Decompyle++
# File: dbs_boot.pyc (Python 3.11)

'''Minimal in-memory vault bootstrap (no engine bytecode or keys here).

Kotlin decrypts the opaque vault through libdbsvault.so and passes the
compressed archive wrapped in Base64 to ``install``.  Modules are unmarshalled
and executed directly from memory through an import hook; nothing is written
to app storage.
'''
from __future__ import annotations
import base64
import importlib.abc as importlib
import importlib.util as importlib
import marshal
import os
import sys
import zlib
_CODES = None

def _parse_archive(raw = None):
    entries = { }
    pos = 0
    total = len(raw)
# WARNING: Decompyle incomplete


class _VaultLoader(importlib.abc.Loader):
    
    def __init__(self, codes):
        self._codes = codes

    
    def create_module(self, spec):
        pass

    
    def exec_module(self, module):
        code = self._codes[module.__name__]
        module.__file__ = '<dbs_vault>/' + module.__name__.replace('.', '/') + '.pyc'
        module.__loader__ = self
        exec(code, module.__dict__)



class _VaultFinder(importlib.abc.MetaPathFinder):
    
    def __init__(self, codes):
        self._codes = codes
        self._loader = _VaultLoader(codes)

    
    def find_spec(self, fullname, path, target = (None, None)):
        if fullname in self._codes:
            return importlib.util.spec_from_loader(fullname, self._loader, origin = '<dbs_vault>')



def install(payload_b64 = None, writable_root = None):
    '''Install the in-memory module finder and import the engine facade.'''
    if writable_root:
        os.environ['LUCKYHUB_ROOT'] = str(writable_root)
# WARNING: Decompyle incomplete

