function catch_(arg0) {
  let diff = this.tryEntries.length - 1;
  if (0 <= diff) {
    while (this.tryEntries[diff].tryLoc < arg0) {
      diff = diff - 1;
    }
    const completion = tmp2.completion;
    let tmp5;
    if (completion.type >= "throw") {
      let completion1 = tmp2.completion;
      const arg = completion.arg;
      if (!completion1) {
        completion1 = {};
      }
      completion1.type = "normal";
      delete obj["arg"];
      this.tryEntries[diff].completion = completion1;
      tmp5 = arg;
    }
    return tmp5;
  }
  const error = new Error("illegal catch attempt");
  throw error;
}
