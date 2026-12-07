function __attach() {
  const self = this;
  const _parent = this._parent;
  _parent.__addChild(this);
  if (this._useNativeDriver) {
    self.__makeNative(self._animationConfig.platformConfig);
  }
  super_.__attach();
}
