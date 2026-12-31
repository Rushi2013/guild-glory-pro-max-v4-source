# Source Generated with Decompyle++
# File: nexvo_engine.pyc (Python 3.11)

from __future__ import annotations
import base64
import json
import os
import random
import socket
import string
import sys
import threading
import time
_LOCK = threading.RLock()
_BOOTED = False
_LAST_ERROR = ''
_AE = None
_VAULT_SHA = 'd30718a97c5f2b8ab34cc6eb63fecb1856705d129a909c17293f02c4a82051ef'
_API_KEY_SHA = '2ee44819e9b4598845141067b281621874d0d5d7af9d8f7e00c1e54715b7d1e3'
_LOOP = {
    'on': False,
    'count': 0,
    'done': 0,
    'entered_at': 0,
    'entered_epoch': None,
    'last_tid': None }
_LOOP_LOCK = threading.Lock()
_LOOP_MATCH_MAX_SECONDS = 900

async def _skip_equip(*args, **kwargs):
    pass
# WARNING: Decompyle incomplete


def _nexvo_name(prefix = (None,)):
    return 'NEXVO' + ''.join(random.choices(string.ascii_uppercase + string.digits, k = 5))


def _nexvo_make_name(*args, **kwargs):
    return 'NEXVO' + ''.join(random.choices(string.ascii_uppercase + string.digits, k = 5))


def _brand_nexvo_names():
    
    try:
        import dbs_branding as _bb
        _bb.NAME_PREFIX = 'NEXVO'
        _bb.PASSWORD_PREFIX = 'NEXVO_PASS_'
        _bb.make_dbs_name = _nexvo_make_name
    except Exception:
        pass

    _targets = []
# WARNING: Decompyle incomplete


def _ae_call(action, payload = (None,)):
    
    try:
        import android_engine as _aem
        if not payload:
            return _aem._call(action, { })
        except Exception:
            e = action
            del e
            return None
            None = 
            del e



def _loop_find_tid(ts):
