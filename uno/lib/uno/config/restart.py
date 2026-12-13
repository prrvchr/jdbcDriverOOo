#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-25 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   Permission is hereby granted, free of charge, to any person obtaining            ║
║   a copy of this software and associated documentation files (the "Software"),     ║
║   to deal in the Software without restriction, including without limitation        ║
║   the rights to use, copy, modify, merge, publish, distribute, sublicense,         ║
║   and/or sell copies of the Software, and to permit persons to whom the Software   ║
║   is furnished to do so, subject to the following conditions:                      ║
║                                                                                    ║
║   The above copyright notice and this permission notice shall be included in       ║
║   all copies or substantial portions of the Software.                              ║
║                                                                                    ║
║   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,                  ║
║   EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES                  ║
║   OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.        ║
║   IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY             ║
║   CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,             ║
║   TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE       ║
║   OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.                                    ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
"""

from typing import Any
from typing import Callable
from typing import ClassVar
from typing import Dict
from typing import List
from typing import Optional


class Restart:
    _initial: ClassVar[Dict[str, Any]] = {}
    _saved: ClassVar[Dict[str, Any]] = {}
    _observers: ClassVar[List[Callable[[bool], None]]] = []

    def __init__(self, callback: Optional[Callable[[bool], None]] = None) -> None:
        self._current: Dict[str, Any] = {}
        self._callback = callback

    def register(self, key: str, value: Any) -> None:
        """Enregistre l'état initial de la session (1 seule fois) et l'état courant."""
        if key not in self._initial:
            self._initial[key] = value
            self._saved[key] = value
        self._current[key] = value
        self._notify()

    def update(self, key: str, value: Any) -> None:
        """Met à jour la valeur en cours lors d'un changement dans l'interface."""
        self._current[key] = value
        self._notify()

    def reset(self) -> None:
        """Réaligne les valeurs en cours sur les dernières valeurs sauvegardées (bouton Rétablir)."""
        for key in self._current:
            if key in self._saved:
                self._current[key] = self._saved[key]
        self._notify()

    def commit(self) -> None:
        """Enregistre les valeurs validées (OK / Appliquer) et notifie les observateurs."""
        self._saved.update(self._current)
        self._notify()
        needed = self.is_needed()
        for observer in self._observers:
            observer(needed)

    @property
    def needed(self) -> bool:
        """Vrai si une option (sauvegardée ou en cours) diffère de l'état au démarrage."""
        other_saved = any(
            self._initial[k] != v
            for k, v in self._saved.items()
            if k not in self._current
        )
        current = any(
            self._initial[k] != v
            for k, v in self._current.items()
            if k in self._initial
        )
        return other_saved or current

    def _notify(self) -> None:
        if self._callback:
            self._callback(self.needed)

    @classmethod
    def addObserver(cls, callback: Callable[[bool], None]) -> None:
        if callback not in cls._observers:
            cls._observers.append(callback)
            callback(cls.is_needed())

    @classmethod
    def removeObserver(cls, callback: Callable[[bool], None]) -> None:
        if callback in cls._observers:
            cls._observers.remove(callback)

    @classmethod
    def is_needed(cls) -> bool:
        """Vrai si au moins une option sauvegardée diffère de l'état au démarrage."""
        return any(cls._initial[k] != v for k, v in cls._saved.items())
