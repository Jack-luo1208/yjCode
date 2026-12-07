function _validateURL(arg0) {
  closure_1_1.default(typeof arg0 === "string", `Invalid URL: should be a string. Was: ${arg0}`);
  closure_1_1.default(arg0, "Invalid URL: cannot be empty");
}
