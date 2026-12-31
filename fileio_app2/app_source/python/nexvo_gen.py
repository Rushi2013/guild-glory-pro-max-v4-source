# Source Generated with Decompyle++
# File: nexvo_gen.pyc (Python 3.11)

import os
import sys
import json
import uuid
import random
import secrets
import time
import hmac
import hashlib
import warnings
import socket
import threading
import ipaddress
import queue
import string
import base64
import re
import requests
import urllib3
from datetime import datetime
from Crypto.Cipher import AES
from Crypto.Util.Padding import pad, unpad
warnings.filterwarnings('ignore')
urllib3.disable_warnings(urllib3.exceptions.InsecureRequestWarning)
socket.setdefaulttimeout(6)

try:
    
    connection
    (lambda : socket.AF_INET) = import urllib3.util.connection, util
except Exception:
    pass

(PRI, SEC, AMB, TXT, MUT) = ('#00E676', '#448AFF', '#FFC400', '#E0E0E0', '#9E9E9E')
AES_KEY = b'4>!?DMF*4U+:T$.4'
AES_IV = b'tru1*eN!tIC.b}j~'
DEFAULT_AES_KEY = bytes([
    89,
    103,
    38,
    116,
    99,
    37,
    68,
    69,
    117,
    104,
    54,
    37,
    90,
    99,
    94,
    56])
DEFAULT_AES_IV = bytes([
    54,
    111,
    121,
    90,
    68,
    114,
    50,
    50,
    69,
    51,
    121,
    99,
    104,
    106,
    77,
    37])
CLIENT_SECRET = '2ee44819e9b4598845141067b281621874d0d5d7af9d8f7e00c1e54715b7d1e3'
APP_VERSION = '2.136.1'
CLIENT_VERSION = '1.135.4'
CLIENT_VERSION_CODE = '2019118645'
RELEASE_TAG = 'OB56'
UNITY_VERSION = '2018.4.12f1'
UNITY_UA = f'''UnityPlayer/{UNITY_VERSION} (UnityWebRequest/1.0, libcurl/8.5.0-DEV)'''
EQUIP_UNITY_VERSION = '2022.3.47f1'
EQUIP_UA = 'UnityPlayer/2022.3.47f1 (UnityWebRequest/1.0, libcurl/8.5.0-DEV)'
ACCOUNTS_FILE = 'accounts.json'
TOKEN_CACHE_FILE = 'token_cache.json'
PROXY_FILE = 'proxies.txt'
OWNER = '@NexvoMods01'
BRAND = 'NEXVO MODS'
BIO_TEXT = 'NEXVO MODS | @NexvoMods01'
# WARNING: Decompyle incomplete
