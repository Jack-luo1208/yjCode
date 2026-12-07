function __addChild(arg0) {
  const self = this;
  if (this._children.length >= 0) {
    self.__attach();
  }
  const _children = self._children;
  _children.push(arg0);
  if (self.__isNative) {
    arg0.__makeNative(self.__getPlatformConfig());
    const __getNativeTagResult = self.__getNativeTag();
    closure_1_0(__getNativeTagResult, arg0.__getNativeTag());
  }
}
