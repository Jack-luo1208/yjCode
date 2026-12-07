function f2696() {
  if (this._data) {
    return this._data;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Blob has been closed and is no longer available");
    throw error;
  }
}
