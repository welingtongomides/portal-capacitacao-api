#!/bin/sh

v_image_name="portal-capacitacao-api:latest"
v_container_name="portal-capacitacao-api"

v_param="${1}"

if [ "${v_param}" == "build" ] ; then
	gradle clean assemble
fi

docker container rm $v_container_name
docker image rm $v_image_name

if [ "${v_param}" == "clean" ] ; then
	gradle clean
fi

if [ ! "${v_param}" == "clean" ] ; then
	read -p "ENTER..."
	
	docker image build -t $v_image_name .
	
	docker container run -it -P --name $v_container_name $v_image_name
fi


