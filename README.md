# Run Configuration Reproduction

There are 2 saved run configs in this repo. `Run Module` runs the Spring App via kotlin toolchain with env var in Run Config. That works. 
The other run config `Application` has the same Env var inside, but it doesn't get picked up, so that the application startup fails.
I've observed the same with jvmArgs for Spring Run configurations in kotlin toolchain projects.