function throwIfAborted() {
  if (this.aborted) {
    throw this.reason;
  }
}
