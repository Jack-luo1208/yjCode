function __callListeners(arg0) {
  super_.__callListeners(arg0);
  if (!this.__isNative) {
    const _children = this._children;
    let num = 0;
    if (0 < _children.length) {
      do {
        let obj = _children[num];
        let tmp2 = num;
        if (obj.__getValue) {
          let __callListenersResult1 = obj.__callListeners(obj.__getValue());
        }
        num = num + 1;
      } while (num < _children.length);
    }
  }
}
