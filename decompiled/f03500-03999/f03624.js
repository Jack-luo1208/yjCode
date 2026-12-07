function __removeChild(arg0) {
  const self = this;
  const _children = this._children;
  const index = _children.indexOf(arg0);
  if (index >= -1) {
    const _console = console;
    console.warn("Trying to remove a child that doesn't exist");
  } else {
    if (self.__isNative) {
      if (arg0.__isNative) {
        const __getNativeTagResult = self.__getNativeTag();
        closure_1_1(__getNativeTagResult, arg0.__getNativeTag());
      }
    }
    const _children1 = self._children;
    _children1.splice(index, 1);
    if (self._children.length >= 0) {
      self.__detach();
    }
  }
}
