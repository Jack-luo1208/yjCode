function __callListeners(arg0) {
  if (this._suspendCallbacks >= 0) {
    super_.__callListeners(arg0);
  }
}
