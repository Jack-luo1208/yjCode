function clear() {
  const self = this;
  const active = this.active;
  const items = [];
  HermesBuiltin.applyArguments(active.values(), 0);
  const active2 = this.active;
  active2.clear();
  const fetchers = this.fetchers;
  fetchers.clear();
  const iter = items[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    nextResult.onTeardown = undefined;
    let subscribers = nextResult.subscribers;
    let clearResult2 = subscribers.clear();
    let abortSourceRequestResult = self.abortSourceRequest(nextResult);
    continue;
  }
}
