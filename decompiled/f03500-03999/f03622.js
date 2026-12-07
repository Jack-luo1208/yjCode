function __makeNative(arg0) {
  const self = this;
  if (!this.__isNative) {
    self.__isNative = true;
    const _children = self._children;
    if (_children.length > 0) {
      let num3;
      for (let num3 = 0; num3 < length; num3 = num3 + 1) {
        let obj = _children[num3];
        let __makeNativeResult = obj.__makeNative(arg0);
        let tmp2 = closure_1_0;
        let __getNativeTagResult = self.__getNativeTag();
        let tmp4 = closure_1_0(__getNativeTagResult, obj.__getNativeTag());
      }
    }
  }
  super_.__makeNative(arg0);
}
