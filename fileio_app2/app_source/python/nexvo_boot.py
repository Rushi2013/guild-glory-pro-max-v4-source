# Source Generated with Decompyle++
# File: nexvo_boot.pyc (Python 3.11)

import sys
import marshal
import struct
import importlib.abc as importlib
import importlib.util as importlib
_CODES = { }

def _parse_archive(raw):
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
        module.__file__ = '<nexvo_vault>/' + module.__name__ + '.pyc'
        module.__loader__ = self
        exec(code, module.__dict__)



class _VaultFinder(importlib.abc.MetaPathFinder):
    
    def __init__(self, codes):
        self._codes = codes
        self._loader = _VaultLoader(codes)

    
    def find_spec(self, fullname, path, target = (None,)):
        if fullname in self._codes:
            return importlib.util.spec_from_loader(fullname, self._loader, origin = '<nexvo_vault>')



def install(raw_bytes):
    global _CODES
    _CODES = _parse_archive(raw_bytes)
    if not (lambda .0: pass# WARNING: Decompyle incomplete
)(sys.meta_path()):
        sys.meta_path.insert(0, _VaultFinder(_CODES))
    import android_engine
    return android_engine

