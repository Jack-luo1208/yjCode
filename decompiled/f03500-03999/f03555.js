function __attach(arg0, arg1) {
  closure_1_4.default(this.__isNative, "Only native driven events need to be attached.");
  this._attachedEvent = closure_1_5(arg0, arg1, this._argMapping, this.__platformConfig);
}
