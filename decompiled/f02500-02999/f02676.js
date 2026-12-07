function createFromParts(arg0, arg1) {
  let lastModified;
  closure_1_2.default(closure_1_1.default, "NativeBlobModule is available.");
  const replaced = "xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx".replace(/[xy]/g, function() { /* body not rendered: F7918 */ });
  const mapped = arg0.map(function() { /* body not rendered: F7919 */ });
  const _default = closure_1_1.default;
  const reduced = mapped.reduce(() => { /* body not rendered: F7920 */ }, 0);
  const fromParts = _default.createFromParts(mapped, replaced);
  const obj = { blobId: replaced, offset: 0, size: reduced, type: null, lastModified: null };
  let str = "";
  const createFromOptions = closure_1_6.createFromOptions;
  if (arg1) {
    str = arg1.type;
  }
  obj.type = str;
  if (arg1) {
    lastModified = arg1.lastModified;
  } else {
    const _Date = Date;
    lastModified = Date.now();
  }
  obj.lastModified = lastModified;
  return createFromOptions(obj);
}
