function track(arg0) {
  const tmp = arg0;
  if (tmp) {
    const self = this;
    const retainResult = this.retain();
    const resolved = Promise.resolve(arg0);
    const catchPromise = resolved.catch(function() { /* body not rendered: F8533 */ });
    catchPromise.then(retainResult);
  }
}
