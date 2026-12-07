function abort(arg0) {
  const self = this;
  const active = this.active;
  const value = active.get(arg0);
  if (value) {
    const items = [];
    HermesBuiltin.applyArguments(value.subscribers, 0);
    if (items.some(function() { /* body not rendered: F9287 */ })) {
      return false;
    } else {
      const active2 = self.active;
      active2.delete(arg0);
      value.onTeardown = undefined;
      const subscribers = value.subscribers;
      subscribers.clear();
      self.abortSourceRequest(value);
      return true;
    }
  } else {
    return false;
  }
}
