function slice(arg0, arg1, arg2) {
  const items = [];
  const bytesSyncResult = this.bytesSync();
  items[0] = bytesSyncResult.slice(arg0, arg1);
  const obj = { type: arg2 };
  const blob = new Blob(items, obj);
  return blob;
}
