function __detach() {
  const self = this;
  closure_129_0 = this;
  if (this.__isNative) {
    const value = closure_1_2.getValue(self.__getNativeTag(), () => { /* body not rendered: F8156 */ });
  }
  self.stopAnimation();
  super_.__detach();
}
