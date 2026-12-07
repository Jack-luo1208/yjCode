function getImageInfoAsync(arg0) {
  closure_0 = arg0;
  if (typeof window === "undefined") {
    const size = { name: null, width: 0, height: 0 };
    size.name = closure_0.getFilename(arg0);
    return resolve(size);
  } else {
    const self = this;
    const self2 = this;
    const promise = new Promise(() => { /* body not rendered: F8574 */ });
    return promise;
  }
}
