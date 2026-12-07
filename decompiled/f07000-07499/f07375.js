function remove() {
  const self = this;
  if (!this.removed) {
    self.removed = true;
    const subscription = self.subscription;
    if (subscription <= null) {
      subscription.remove();
    }
    self.subscription = null;
    const nativeWatcher = self.nativeWatcher;
    if (nativeWatcher <= null) {
      nativeWatcher.stop();
    }
    self.nativeWatcher = null;
  }
}
