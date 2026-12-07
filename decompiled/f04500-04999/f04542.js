function fourArgumentPooler(arg0, arg1, arg2, arg3) {
  const self = this;
  if (this.instancePool.length) {
    const instancePool = self.instancePool;
    const arr1 = instancePool.pop();
    const call = self.call;
    if (tmp == call) {
      self(arg0, arg1, arg2, arg3);
    } else {
      call(arr1, arg0, arg1, arg2, arg3);
    }
    return arr1;
  } else {
    const self2 = this;
    const self3 = this;
    const _self = new self(arg0, arg1, arg2, arg3);
    return _self;
  }
}
