function __detach(arg0, arg1) {
  closure_1_4.default(this.__isNative, "Only native driven events need to be detached.");
  if (this._attachedEvent) {
    const _attachedEvent = this._attachedEvent;
    _attachedEvent.detach();
  }
}
