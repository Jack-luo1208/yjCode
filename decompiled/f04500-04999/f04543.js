function standardReleaser(arg0) {
  const self = this;
  closure_1_0.default(arg0 instanceof self, "Trying to release an instance into a pool of a different type.");
  arg0.destructor();
  if (self.instancePool.length < self.poolSize) {
    const instancePool = self.instancePool;
    instancePool.push(arg0);
  }
}
