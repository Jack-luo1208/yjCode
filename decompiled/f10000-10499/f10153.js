function e(arg0, arg1) {
  const self = this;
  let str = arg1;
  const tmp = arg0 || "";
  this.message = tmp;
  if (!arg1) {
    str = "Error";
  }
  self.name = str;
  if (Error.captureStackTrace) {
    const _Error = Error;
    Error.captureStackTrace(self, self.constructor);
  }
}
