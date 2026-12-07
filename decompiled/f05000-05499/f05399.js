function validateURL(arg0) {
  closure_1_0.default(typeof arg0 === "string", `Invalid URL: should be a string. Was: ${arg0}`);
  closure_1_0.default(arg0, "Invalid URL: cannot be empty");
}
