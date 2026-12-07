function share(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  const tmp = closure_1_1;
  let tmp2 = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp2 = arg0 !== null;
  }
  tmp(tmp2, "Content to share must be a valid object");
  const tmp4 = typeof arg0.url === "string" || typeof arg0.message === "string";
  tmp(tmp4, "At least one of URL or message is required");
  let tmp6 = typeof obj === "object";
  if (typeof obj === "object") {
    tmp6 = obj !== null;
  }
  tmp(tmp6, "Options must be a valid object");
  tmp(closure_1_0.default, "ShareModule should be registered on Android.");
  const tmp10 = arg0.title == null || typeof arg0.title === "string";
  tmp(tmp10, "Invalid title: title should be a string.");
  const obj1 = { title: arg0.title, message: null };
  let message;
  const tmp8 = closure_1_0;
  if (typeof arg0.message === "string") {
    message = arg0.message;
  }
  obj1.message = message;
  const _default = tmp8.default;
  const shareResult = _default.share(obj1, obj.dialogTitle);
  return shareResult.then(() => { /* body not rendered: F8503 */ });
}
