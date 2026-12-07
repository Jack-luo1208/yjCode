function _withSuspendedCallbacks(arg0) {
  this._suspendCallbacks = this._suspendCallbacks + 1;
  arg0();
  this._suspendCallbacks = this._suspendCallbacks - 1;
}
