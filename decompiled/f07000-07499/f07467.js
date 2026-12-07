function ensureValidKey(arg0) {
  let isMatch = typeof arg0 === "string";
  if (typeof arg0 === "string") {
    const obj = /^[\w.-]+$/;
    isMatch = obj.test(arg0);
  }
  if (!isMatch) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Invalid key provided to SecureStore. Keys must not be empty and contain only alphanumeric characters, \".\", \"-\", and \"_\".");
    throw error;
  }
}
