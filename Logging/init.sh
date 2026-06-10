#!/bin/bash
#
# https://community.sonarsource.com/t/docker-install-elastic-search-vm-max-map-count/37270

su root -c 'sysctl -w vm.max_map_count=262144'

