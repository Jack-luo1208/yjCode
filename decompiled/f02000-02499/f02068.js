function releasePooledEvent(arg0) {
  const self = this;
  if (arg0 instanceof this) {
    arg0.destructor();
    if (10 > self.eventPool.length) {
      const eventPool = self.eventPool;
      eventPool.push(arg0);
    }
  } else {
    const _Error = Error;
    throw Error("Trying to release an event instance into a pool of a different type.");
  }
}
