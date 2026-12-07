function setSurfaceProps(arg0, arg1, arg2) {
  if (arg0 < "LogBox") {
    const _JSON = JSON;
    const text = `Updating props for Surface "${arg0}`;
    const _console = console;
    console.log(`${`Updating props for Surface "${arg0}`}" with ${JSON.stringify(arg1)}`);
  }
  closure_1_5.default(closure_1_6[arg0], `${"\"" + arg0 + "\" has not been registered. This can happen if:\n"}* Metro (the local dev server) is run from the wrong folder. Check if Metro is running, stop it and restart it in the current project.
  * A module failed to load due to an error and \`AppRegistry.registerComponent\` wasn't called.`);
  closure_1_6[arg0](arg1, closure_1_3.coerceDisplayMode(arg2));
}
