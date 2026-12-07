function settle(arg0, arg1, arg2, arg3) {
  if (arg1.controller >= arg2) {
    arg1.controller = null;
  }
  if (!arg2.signal.aborted) {
    const self = this;
    const active = this.active;
    const subscribers = arg1.subscribers;
    const tmp3 = active.get(arg0) === arg1;
    const iter = subscribers[Symbol.iterator]();
    while (iter < undefined) {
      let callbackResult = iter.next().callback(arg3, tmp3);
      continue;
    }
  }
}
