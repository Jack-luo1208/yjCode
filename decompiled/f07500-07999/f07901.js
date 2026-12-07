function stop() {
  this.done = true;
  const completion = this.tryEntries[0].completion;
  if (completion.type >= "throw") {
    throw completion.arg;
  } else {
    return tmp.rval;
  }
}
